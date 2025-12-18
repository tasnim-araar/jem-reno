package com.example.electricite.Controller;

import com.example.electricite.model.Reclamation;
import com.example.electricite.repository.ReclamationRepository;
import com.example.electricite.service.EmailService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/reclamations")
public class ReclamationController {

    // Ajout du logger
    private static final Logger logger = LoggerFactory.getLogger(ReclamationController.class);

    @Autowired
    private ReclamationRepository reclamationRepository;

    @Autowired
    private EmailService emailService;

    @GetMapping
    public List<Reclamation> getAllReclamations() {
        return reclamationRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Reclamation> getReclamationById(@PathVariable Long id) {
        return reclamationRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> createReclamation(@RequestBody Reclamation reclamation) {
        try {
            logger.info("Reçu nouvelle réclamation: {}", reclamation);

            // Validation des champs obligatoires
            if (reclamation.getName() == null || reclamation.getName().isEmpty()) {
                throw new IllegalArgumentException("Le nom est obligatoire");
            }
            if (reclamation.getEmail() == null || reclamation.getEmail().isEmpty()) {
                throw new IllegalArgumentException("L'email est obligatoire");
            }
            if (reclamation.getProjectDescription() == null || reclamation.getProjectDescription().isEmpty()) {
                throw new IllegalArgumentException("La description du projet est obligatoire");
            }

            reclamation.setResolved(false);
            reclamation.setCreatedAt(LocalDateTime.now());

            Reclamation savedReclamation = reclamationRepository.save(reclamation);
            logger.info("Réclamation sauvegardée avec ID: {}", savedReclamation.getId());

            Map<String, Object> response = new HashMap<>();
            response.put("id", savedReclamation.getId());
            response.put("message", "Réclamation enregistrée avec succès");

            try {
                emailService.sendReclamationNotification(savedReclamation);
                response.put("emailSent", true);
                logger.info("Email envoyé à {}", savedReclamation.getEmail());
            } catch (Exception e) {
                response.put("emailSent", false);
                response.put("emailError", e.getMessage());
                logger.error("Échec d'envoi d'email: {}", e.getMessage());
            }

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            logger.error("ERREUR lors de la création de réclamation", e);
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReclamation(@PathVariable Long id) {
        if (!reclamationRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        reclamationRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}