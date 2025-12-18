// src/components/Contact.jsx
import React, { useState } from 'react';
import ReclamationService from '../services/reclamationService';
import { useAuth } from '../context/AuthContext';
import './css/Contact.css';

const Contact = () => {
  const { authToken } = useAuth();
  const [form, setForm] = useState({
    name: '',
    email: '',
    phone: '',
    address: '',
    serviceType: '',
    projectDescription: ''
  });
  const [success, setSuccess] = useState(false);
  const [error, setError] = useState(null);
  const [reclamationId, setReclamationId] = useState(null);
  const [emailStatus, setEmailStatus] = useState(null);

  const handleChange = (e) => {
    const { name, value } = e.target;
    setForm(prev => ({ ...prev, [name]: value }));
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError(null); setReclamationId(null); setEmailStatus(null);
    try {
      const response = await ReclamationService.createReclamation(form, authToken);
      if (response.id) setReclamationId(response.id);
      if (response.emailSent !== undefined) setEmailStatus(response.emailSent ? 'sent' : 'failed');
      setSuccess(true);
      setForm({ name: '', email: '', phone: '', address: '', serviceType: '', projectDescription: '' });
    } catch (err) {
      setError(err.message || 'Erreur lors de l\'envoi de votre demande');
      console.error(err);
    }
  };

  return (
    <section id="contact">
      {success && <>
        <div className="success-popup">
          <div style={{ fontSize: '80px', color: '#28a745', marginBottom: '20px' }}>✓</div>
          <h2 style={{ color: '#0a2e5a', marginBottom: '15px' }}>Réclamation enregistrée !</h2>
          {reclamationId && <p style={{ color: '#333', fontSize: '1.1rem', marginBottom: '15px' }}>Votre numéro de réclamation : <strong>#{reclamationId}</strong></p>}
          {emailStatus && (
            <div className="status">
              {emailStatus === 'sent' ? <><span style={{ color: '#28a745' }}>✓</span>Email envoyé à l'administrateur</> : <><span style={{ color: '#ffc107' }}>⚠️</span>Échec d'envoi de l'email</>}
            </div>
          )}
          <button onClick={() => setSuccess(false)}>Fermer</button>
        </div>
        <div className="success-overlay"></div>
      </>}

      <div className="contact-grid">
        <div className="contact-info">
          <h2><span></span>Contactez-nous</h2>
          <div>
            <h3>Coordonnées</h3>
            <p><strong>Téléphone:</strong> 06 65 32 94 79</p>
            <p><strong>Email:</strong> jem.renoelec@gmail.com</p>
            <p><strong>Zone d'intervention:</strong> Toulouse et ses alentours</p>
          </div>
          <div>
            <h3>Horaires</h3>
            <p><strong>Lun-Ven:</strong> 8h - 19h</p>
            <p><strong>Samedi:</strong> 9h - 13h</p>
          </div>
        </div>

        <div className="contact-form">
          <div className="form-container">
            <h3>Demande de devis</h3>
            {error && <div className="error-message">⚠️ {error}</div>}
            <form onSubmit={handleSubmit}>
              {['name','email','phone','address'].map(field => (
                <div key={field}>
                  <label>{field === 'name' ? 'Nom complet' : field.charAt(0).toUpperCase() + field.slice(1)}</label>
                  <input type={field==='email'?'email':field==='phone'?'tel':'text'} name={field} value={form[field]} onChange={handleChange} required />
                </div>
              ))}

              <div>
                <label>Type de service</label>
                <select name="serviceType" value={form.serviceType} onChange={handleChange} required>
                  <option value="" disabled>Sélectionnez un service</option>
                  <option>Électricité générale</option>
                  <option>VMC</option>
                  <option>Placo & Isolation</option>
                  <option>Faux plafonds</option>
                  <option>Cloisons</option>
                  <option>Autre</option>
                </select>
              </div>

              <div>
                <label>Décrivez votre projet...</label>
                <textarea name="projectDescription" value={form.projectDescription} onChange={handleChange} required rows="5"></textarea>
              </div>

              <button type="submit">Envoyer la demande</button>
            </form>
          </div>
        </div>
      </div>
    </section>
  );
};

export default Contact;
