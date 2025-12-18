package com.example.electricite.Controller;

import com.example.electricite.model.Album;
import com.example.electricite.model.Photo;
import com.example.electricite.repository.AlbumRepository;
import com.example.electricite.repository.PhotoRepository;
import com.example.electricite.service.StorageService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/admin/albums")
public class AlbumAdminController {

    private final StorageService storageService;
    private final AlbumRepository albumRepository;
    private final PhotoRepository photoRepository;

    public AlbumAdminController(
            StorageService storageService,
            AlbumRepository albumRepository,
            PhotoRepository photoRepository
    ) {
        this.storageService = storageService;
        this.albumRepository = albumRepository;
        this.photoRepository = photoRepository;
    }

    @PostMapping
    public ResponseEntity<Album> createAlbum(@RequestBody Album album) {
        Album savedAlbum = albumRepository.save(album);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedAlbum);
    }

    @GetMapping
    public ResponseEntity<List<Album>> getAllAlbums() {
        List<Album> albums = albumRepository.findAll();
        return ResponseEntity.ok(albums);
    }

    @GetMapping("/{albumId}")
    public ResponseEntity<Album> getAlbumById(@PathVariable Long albumId) {
        return albumRepository.findById(albumId)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Album non trouvé avec l'ID: " + albumId
                ));
    }

    @PostMapping("/{albumId}/photos")
    public ResponseEntity<Photo> uploadPhoto(
            @PathVariable Long albumId,
            @RequestParam("file") MultipartFile file) {

        Album album = albumRepository.findById(albumId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Album non trouvé avec l'ID: " + albumId
                ));

        String fileName = storageService.store(file);

        Photo photo = new Photo();
        photo.setImagePath(fileName);
        photo.setAlbum(album);

        Photo savedPhoto = photoRepository.save(photo);

        // Mise à jour de la relation
        album.getPhotos().add(savedPhoto);
        albumRepository.save(album);

        return ResponseEntity.status(HttpStatus.CREATED).body(savedPhoto);
    }

    @GetMapping("/{albumId}/photos")
    public ResponseEntity<List<Photo>> getAlbumPhotos(@PathVariable Long albumId) {
        if (!albumRepository.existsById(albumId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Album non trouvé avec l'ID: " + albumId
            );
        }

        List<Photo> photos = photoRepository.findByAlbumId(albumId);
        return ResponseEntity.ok(photos);
    }

    @DeleteMapping("/{albumId}")
    public ResponseEntity<Void> deleteAlbum(@PathVariable Long albumId) {
        if (!albumRepository.existsById(albumId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Album non trouvé avec l'ID: " + albumId
            );
        }

        // Supprimer d'abord toutes les photos
        photoRepository.deleteByAlbumId(albumId);

        // Puis supprimer l'album
        albumRepository.deleteById(albumId);

        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/photos/{photoId}")
    public ResponseEntity<Void> deletePhoto(@PathVariable Long photoId) {
        if (!photoRepository.existsById(photoId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Photo non trouvée avec l'ID: " + photoId
            );
        }

        photoRepository.deleteById(photoId);
        return ResponseEntity.noContent().build();
    }
}