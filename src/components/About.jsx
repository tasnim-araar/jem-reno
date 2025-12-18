// src/components/About.jsx
import React from 'react';
import './css/About.css';

const About = () => {
  return (
    <section id="about">
      <div className="about-grid">
        <div>
          <h2>À propos de nous</h2>
          
          <p>
            <strong>JEM RENO ELECTRIQUE</strong> est une entreprise spécialisée dans les travaux d'électricité et de second œuvre, basée à Toulouse.
          </p>
          
          <p>
            Dirigée par Yosri Jemai, notre entreprise s'engage à fournir des services de qualité, conformes aux normes en vigueur, avec une intervention rapide et efficace.
          </p>
          
          <p>
            Notre expertise couvre tous les domaines de l'électricité résidentielle et commerciale, ainsi que les travaux de plâtrerie et d'isolation.
          </p>
        </div>
        
        <div>
          <img 
            src="/images/A_propos.jpeg" 
            alt="Logo JEM RENO ELECTRIQUE"
          />
        </div>
      </div>
    </section>
  );
};

export default About;
