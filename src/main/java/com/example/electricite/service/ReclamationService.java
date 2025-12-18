package com.example.electricite.service;

import com.example.electricite.dto.ReclamationDto;
import com.example.electricite.model.Reclamation;
import com.example.electricite.model.Reponse;
import com.example.electricite.model.User;
import com.example.electricite.repository.ReclamationRepository;
import com.example.electricite.repository.ReponseRepository;
import com.example.electricite.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ReclamationService {

    private final ReclamationRepository reclamationRepository;
    private final UserRepository userRepository;
    private final ReponseRepository reponseRepository;

    @Autowired
    public ReclamationService(ReclamationRepository reclamationRepository,
                              UserRepository userRepository,
                              ReponseRepository reponseRepository) {
        this.reclamationRepository = reclamationRepository;
        this.userRepository = userRepository;
        this.reponseRepository = reponseRepository;
    }

    public List<Reclamation> getAllReclamations() {
        return reclamationRepository.findAll();
    }

    public Reclamation saveReclamation(Reclamation reclamation) {
        return reclamationRepository.save(reclamation);
    }

    public Reclamation createReclamation(Reclamation reclamation, Long clientId) {
        Optional<User> client = userRepository.findById(clientId);
        if (client.isPresent()) {
            reclamation.setClient(client.get()); // Utilisez setClient() au lieu de setUser()
            return reclamationRepository.save(reclamation);
        } else {
            throw new RuntimeException("Client not found with id: " + clientId);
        }
    }

    public List<Reclamation> getUnresolvedReclamations() {
        return reclamationRepository.findByResolvedFalse();
    }

    public Reponse addResponse(Reponse reponse, Long reclamationId, Long adminId) {
        Reclamation reclamation = reclamationRepository.findById(reclamationId)
                .orElseThrow(() -> new RuntimeException("Reclamation not found"));

        User admin = userRepository.findById(adminId)
                .orElseThrow(() -> new RuntimeException("Admin not found"));

        reponse.setReclamation(reclamation);
        reponse.setAdmin(admin);

        reclamation.setResolved(true);
        reclamationRepository.save(reclamation);
        return reponseRepository.save(reponse);
    }

    public List<Reclamation> getReclamationsByClient(Long clientId) {
        return reclamationRepository.findByClientId(clientId);
    }


    public void create(ReclamationDto dto) {
        Reclamation rec = new Reclamation();
        rec.setName(dto.getName());
        rec.setEmail(dto.getEmail());
        rec.setPhone(dto.getPhone());
        rec.setAddress(dto.getAddress());
        rec.setServiceType(dto.getServiceType());
        rec.setProjectDescription(dto.getProjectDescription());
        rec.setResolved(false); // valeur par défaut
        // createdAt est déjà défini automatiquement dans l'entité
        reclamationRepository.save(rec);
    }



}