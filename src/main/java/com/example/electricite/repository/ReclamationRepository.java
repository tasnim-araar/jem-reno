package com.example.electricite.repository;

import com.example.electricite.model.Reclamation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReclamationRepository extends JpaRepository<Reclamation, Long> {
    // Trouver les réclamations non résolues
    List<Reclamation> findByResolvedFalse();

    // Trouver les réclamations par client
    List<Reclamation> findByClientId(Long clientId);
}