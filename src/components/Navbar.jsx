import React, { useState } from 'react';
import { Link } from 'react-scroll';
import { FaBars, FaTimes } from 'react-icons/fa';
import './css/Navbar.css';

const Navbar = () => {
  const [isOpen, setIsOpen] = useState(false);

  const toggleMenu = () => setIsOpen(!isOpen);

  const navItems = [
    { id: 'home', label: 'Accueil' },
    { id: 'about', label: 'À propos' },
    { id: 'services', label: 'Services' },
    { id: 'realisations', label: 'Nos Réalisations' },
    { id: 'contact', label: 'Contact' },
  ];

  return (
    <nav className="nav">
      <div className="nav-container">
        <div className="logo">
          <img src="/logoo.png" alt="Logo JEM RENO" className="logo-img" />
          <span className="logo-highlight">JEM RENO</span> ELECTRIQUE
        </div>

        {/* Menu desktop */}
        <div className="nav-links">
          {navItems.map((item) => (
            <Link
              key={item.id}
              to={item.id.toLowerCase()}  // correspond aux ids dans Services.jsx
              spy={true}
              smooth={true}
              offset={-70}  // ajusté pour la navbar fixe
              duration={500}
              className="nav-link"
              activeClass="active"
            >
              {item.label}
            </Link>
          ))}
        </div>

        {/* Icône hamburger mobile */}
        <div className="mobile-menu-icon" onClick={toggleMenu}>
          {isOpen ? <FaTimes size={24} /> : <FaBars size={24} />}
        </div>
      </div>

      {/* Menu mobile */}
      <div className={`mobile-menu ${isOpen ? 'open' : ''}`}>
        {navItems.map((item) => (
          <Link
            key={item.id}
            to={item.id.toLowerCase()}
            spy={true}
            smooth={true}
            offset={-70}
            duration={500}
            className="mobile-nav-link"
            activeClass="active"
            onClick={() => setIsOpen(false)}
          >
            {item.label}
          </Link>
        ))}
      </div>
    </nav>
  );
};

export default Navbar;
