// src/components/Footer.jsx
import React from 'react';
import './css/Footer.css';

const Footer = () => {
  const currentYear = new Date().getFullYear();

  return (
    <footer>
      {/* Effet décoratif */}
      <div className="decorative-bar"></div>

      <div className="footer-container">
        {/* Section réseaux sociaux */}
        <div className="socials">
          <a href="https://www.facebook.com/share/1FG99txLW4/" target="_blank" rel="noopener noreferrer">
            <i className="fab fa-facebook-f"></i>
          </a>
          <a href="https://www.instagram.com/electricien_31700?igsh=MXh3bTRqYTFkaXprZg==" target="_blank" rel="noopener noreferrer">
            <i className="fab fa-instagram"></i>
          </a>
        </div>

        {/* Section copyright */}
        <div className="copyright">
          <p>© {currentYear} JEM RENO ELECTRIQUE. Tous droits réservés.</p>
          <p>Site web réalisé avec passion pour votre satisfaction</p>
        </div>
      </div>
    </footer>
  );
};

export default Footer;
