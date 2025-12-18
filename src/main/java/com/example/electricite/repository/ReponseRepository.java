package com.example.electricite.repository;

import com.example.electricite.model.Reponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReponseRepository extends JpaRepository<Reponse, Long> {
    // Méthodes personnalisées si nécessaire
    // Exemple: Trouver toutes les réponses pour une réclamation spécifique
    // List<Reponse> findByReclamationId(Long reclamationId);
}