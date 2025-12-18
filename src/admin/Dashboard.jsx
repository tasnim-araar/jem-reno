import { useState } from 'react';
import AlbumManager from './AlbumManager';
import { useAuth } from '../context/AuthContext';

const Dashboard = () => {
    const [activeTab, setActiveTab] = useState('albums');
    const { logout } = useAuth();

    return (
        <div className="admin-dashboard">
            <header>
                <h1>Tableau de bord Admin</h1>
                <button onClick={logout}>Déconnexion</button>
            </header>
            
            <nav>
                <button 
                    className={activeTab === 'albums' ? 'active' : ''}
                    onClick={() => setActiveTab('albums')}
                >
                    Albums
                </button>
                <button 
                    className={activeTab === 'photos' ? 'active' : ''}
                    onClick={() => setActiveTab('photos')}
                >
                    Photos
                </button>
            </nav>
            
            <div className="tab-content">
                {activeTab === 'albums' && <AlbumManager />}
                {activeTab === 'photos' && <div>Gestion des photos (à implémenter)</div>}
            </div>
        </div>
    );
};

export default Dashboard;