import React, { useState } from 'react';
import Gallery from './Gallery';
import RealisationSection from './RealisationSection';

// Importer tous les albums
import electriciteAlbum from '../data/albums/electricite.json';
import partieElectriqueAlbum from '../data/albums/partieElectrique.json';

import './css/Services.css';

const Services = () => {
  const [showGallery, setShowGallery] = useState(false);
  const [currentGallery, setCurrentGallery] = useState(null);

  const allAlbums = [electriciteAlbum, partieElectriqueAlbum];
  const realisationAlbums = allAlbums.filter(album => album.id === "partieElectrique");
  const findAlbumById = (id) => allAlbums.find(album => album.id === id);

  const openGallery = (albumId) => {
    const album = findAlbumById(albumId);
    if (album) {
      setCurrentGallery(album);
      setShowGallery(true);
    }
  };

  return (
    <section>
      {/* Services Section */}
      <section id="services" className="services-section">
        <h2 className="section-title">
          Nos Services
          <div className="title-underline"></div>
        </h2>

        <div className="services-grid">
          {/* Service 1 */}
          <div className="service-card">
            <div className="service-image">
              <img src="/images/services/ARELECTRICITE.jpg" alt="Électricité générale" />
            </div>
            <h3>Électricité Générale</h3>
            <p>Installation neuve, rénovation complète et dépannage électrique pour votre maison ou entreprise.</p>
          </div>

          {/* Service 2 */}
          <div className="service-card">
            <div className="service-image">
              <img src="/images/services/Installation-VMC.jpg" alt="VMC" />
            </div>
            <h3>VMC</h3>
            <p>Installation et dépannage de ventilation mécanique contrôlée pour un air sain dans votre habitat.</p>
          </div>

          {/* Service 3 */}
          <div className="service-card">
            <div className="service-image">
              <img src="/images/services/placo_isolation.jpeg" alt="Placo & Isolation" />
            </div>
            <h3>Placo & Isolation</h3>
            <p>Travaux de plâtrerie, isolation thermique et phonique, faux plafonds et cloisons.</p>
          </div>
        </div>
      </section>

      {/* Réalisations Section */}
      <section id="realisations" className="realisations-section">
        <h2 className="section-title">
          Nos Réalisations
          <div className="title-underline"></div>
        </h2>

        <RealisationSection albums={realisationAlbums} onViewAlbum={openGallery} />
      </section>

      {/* Bouton Devis */}
      <div className="devis-button-container">
        <a href="#contact" className="devis-button">Demander un devis</a>
      </div>

      {showGallery && currentGallery && (
        <Gallery title={currentGallery.title} images={currentGallery.images} onClose={() => setShowGallery(false)} />
      )}
    </section>
  );
};

export default Services;
