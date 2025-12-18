package com.example.electricite.Controller;

import com.example.electricite.model.Reclamation;
import com.example.electricite.model.Reponse;
import com.example.electricite.service.ReclamationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/admin")
@PreAuthorize("hasRole('ADMIN')")
public class UserController {

    @Autowired
    private ReclamationService reclamationService;

    @GetMapping("/reclamations")
    public ResponseEntity<List<Reclamation>> getUnresolvedReclamations() {
        return ResponseEntity.ok(reclamationService.getUnresolvedReclamations());
    }

    @PostMapping("/reponses")
    public ResponseEntity<Reponse> createResponse(
            @RequestBody Reponse reponse,
            @RequestParam Long reclamationId,
            @RequestParam Long adminId) {

        Reponse saved = reclamationService.addResponse(reponse, reclamationId, adminId);
        return ResponseEntity.ok(saved);
    }
}