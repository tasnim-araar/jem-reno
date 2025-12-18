// src/components/Gallery.jsx
import React, { useState } from 'react';
import './css/Gallery.css';

const Gallery = ({ title, images, onClose }) => {
  const [currentIndex, setCurrentIndex] = useState(0);

  return (
    <div className="gallery-overlay">
      <h3 className="gallery-title">{title}</h3>

      <div className="gallery-image-container">
        <button
          className="gallery-button left"
          onClick={() => setCurrentIndex(prev => Math.max(0, prev - 1))}
          disabled={currentIndex === 0}
        >
          &lt;
        </button>

        <img 
          src={images[currentIndex]} 
          alt={`${title} ${currentIndex + 1}`} 
        />

        <button
          className="gallery-button right"
          onClick={() => setCurrentIndex(prev => Math.min(images.length - 1, prev + 1))}
          disabled={currentIndex === images.length - 1}
        >
          &gt;
        </button>
      </div>

      <div className="gallery-thumbnails">
        {images.map((img, index) => (
          <img
            key={index}
            src={img}
            alt={`Miniature ${index + 1}`}
            className={currentIndex === index ? 'active' : ''}
            onClick={() => setCurrentIndex(index)}
          />
        ))}
      </div>

      <div className="gallery-counter">
        {currentIndex + 1} / {images.length}
      </div>

      <button className="gallery-close" onClick={onClose}>
        &times;
      </button>
    </div>
  );
};

export default Gallery;
