import React from 'react';
import './css/Realisation.css';

const RealisationCard = ({ album, onViewAlbum }) => {
  return (
    <div className="realisation-card">
      <div className="realisation-card-image">
        <img src={album.images[0]} alt={album.title} />
        <div className="photo-count">{album.images.length} photos</div>
      </div>
      <div className="realisation-card-content">
        <h4>{album.title}</h4>
        <button onClick={() => onViewAlbum(album.id)}>
          Voir l'album complet
        </button>
      </div>
    </div>
  );
};

export default RealisationCard;
