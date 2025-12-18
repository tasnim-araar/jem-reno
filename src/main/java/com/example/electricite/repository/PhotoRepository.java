package com.example.electricite.repository;

import com.example.electricite.model.Album;
import com.example.electricite.model.Photo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public interface PhotoRepository extends JpaRepository<Photo, Long> {

    // Trouver toutes les photos d'un album
    List<Photo> findByAlbumId(Long albumId);

    // Trouver une photo par son chemin
    Optional<Photo> findByImagePath(String imagePath);

    // Compter le nombre de photos dans un album
    long countByAlbumId(Long albumId);

    // Supprimer toutes les photos d'un album
    @Transactional
    @Modifying
    @Query("DELETE FROM Photo p WHERE p.album.id = :albumId")
    void deleteByAlbumId(@Param("albumId") Long albumId);

    // Trouver la première photo d'un album
    Optional<Photo> findFirstByAlbumIdOrderByIdAsc(Long albumId);

    // Trouver les photos récentes (par album)
    List<Photo> findTop3ByAlbumIdOrderByIdDesc(Long albumId);

    // Mettre à jour le chemin d'une photo
    @Transactional
    @Modifying
    @Query("UPDATE Photo p SET p.imagePath = :newPath WHERE p.id = :photoId")
    void updateImagePath(@Param("photoId") Long photoId, @Param("newPath") String newPath);
}