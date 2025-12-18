import React from 'react';
import RealisationCard from './RealisationCard';
import './css/Realisation.css';

const RealisationSection = ({ id, albums, onViewAlbum }) => {
  return (
    <div id={id} className="realisation-grid">
      {albums.map(album => (
        <RealisationCard 
          key={album.id} 
          album={album} 
          onViewAlbum={onViewAlbum} 
        />
      ))}
    </div>
  );
};


export default RealisationSection;
