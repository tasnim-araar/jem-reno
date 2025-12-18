package com.example.electricite.service;

import com.example.electricite.model.Reclamation;
import com.example.electricite.model.Reponse;
import com.example.electricite.model.User;
import com.example.electricite.repository.ReclamationRepository;
import com.example.electricite.repository.ReponseRepository;
import com.example.electricite.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReponseService {

    @Autowired
    private ReponseRepository reponseRepository;

    @Autowired
    private ReclamationRepository reclamationRepository;

    @Autowired
    private UserRepository userRepository;

    public Reponse ajouterReponse(Long reclamationId, Long adminId, String contenu) {
        Reclamation reclamation = reclamationRepository.findById(reclamationId)
                .orElseThrow(() -> new RuntimeException("Réclamation non trouvée"));

        User admin = userRepository.findById(adminId)
                .orElseThrow(() -> new RuntimeException("Admin non trouvé"));

        Reponse reponse = new Reponse();
        reponse.setContenu(contenu);
        reponse.setDateReponse(LocalDateTime.now());
        reponse.setAdmin(admin);
        reponse.setReclamation(reclamation);

        // Marquer la réclamation comme traitée
        reclamation.setResolved(true);
        reclamationRepository.save(reclamation);

        return reponseRepository.save(reponse);
    }

    public List<Reponse> getReponsesByReclamation(Long reclamationId) {
        return reponseRepository.findAll()
                .stream()
                .filter(rep -> rep.getReclamation().getId().equals(reclamationId))
                .toList();
    }
}
