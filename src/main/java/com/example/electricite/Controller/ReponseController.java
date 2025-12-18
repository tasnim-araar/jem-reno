package com.example.electricite.Controller;

import com.example.electricite.model.Reponse;
import com.example.electricite.service.ReponseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reponses")
@CrossOrigin(origins = "*")
public class ReponseController {

    @Autowired
    private ReponseService reponseService;

    @PostMapping
    public ResponseEntity<Reponse> ajouterReponse(
            @RequestParam Long reclamationId,
            @RequestParam Long adminId,
            @RequestBody String contenu) {

        Reponse reponse = reponseService.ajouterReponse(reclamationId, adminId, contenu);
        return ResponseEntity.ok(reponse);
    }

    @GetMapping("/reclamation/{reclamationId}")
    public ResponseEntity<List<Reponse>> getReponsesParReclamation(@PathVariable Long reclamationId) {
        return ResponseEntity.ok(reponseService.getReponsesByReclamation(reclamationId));
    }
}
