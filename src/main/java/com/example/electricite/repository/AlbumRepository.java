package com.example.electricite.repository;

import com.example.electricite.model.Album;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AlbumRepository extends JpaRepository<Album, Long> {

    // Trouver un album par titre (exact match)
    Optional<Album> findByTitle(String title);

    // Trouver des albums par titre (contient)
    List<Album> findByTitleContainingIgnoreCase(String title);

    // Trouver des albums par catégorie
    List<Album> findByCategory(String category);

    // Trouver les albums avec plus de X photos
    @Query("SELECT a FROM Album a WHERE SIZE(a.photos) > :minPhotos")
    List<Album> findAlbumsWithMoreThanXPhotos(@Param("minPhotos") int minPhotos);

    // Compter le nombre d'albums par catégorie
    @Query("SELECT a.category, COUNT(a) FROM Album a GROUP BY a.category")
    List<Object[]> countAlbumsByCategory();

    // Trouver les albums récents (avec pagination)
    List<Album> findTop5ByOrderByIdDesc();
}