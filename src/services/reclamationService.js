// src/services/reclamationService.js
import api from './api';

const ReclamationService = {
    createReclamation: async (reclamationData, authToken) => {
        try {
            const config = {
                headers: {
                    'Content-Type': 'application/json'
                }
            };
            
            if (authToken) {
                config.headers['Authorization'] = `Bearer ${authToken}`;
            }
            
            // Endpoint corrigé avec le préfixe /api
            const response = await api.post('/api/reclamations', reclamationData, config);
            
            return response.data;
        } catch (error) {
            let errorMessage = 'Erreur lors de l\'envoi de votre demande';
            
            if (error.response) {
                if (error.response.status === 400) {
                    errorMessage = 'Données invalides: ' + 
                        Object.values(error.response.data.errors || {}).join(', ');
                } else if (error.response.status === 404) {
                    errorMessage = 'Endpoint non trouvé. Vérifiez la configuration du serveur.';
                } else if (error.response.status === 500) {
                    errorMessage = 'Erreur serveur, veuillez réessayer plus tard';
                }
            } else if (error.request) {
                errorMessage = 'Le serveur ne répond pas, vérifiez votre connexion';
            }
            
            throw new Error(errorMessage);
        }
    }
};

export default ReclamationService;