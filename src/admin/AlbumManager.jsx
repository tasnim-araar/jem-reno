import { useState, useEffect } from 'react';
import PhotoUploader from './PhotoUploader';
import { useAuth } from '../context/AuthContext';

const AlbumManager = () => {
    const [albums, setAlbums] = useState([]);
    const [newAlbum, setNewAlbum] = useState({ title: '', category: '' });
    const [selectedAlbum, setSelectedAlbum] = useState(null);
    const { getAuthHeader } = useAuth();

    useEffect(() => {
        fetchAlbums();
    }, []);

    const fetchAlbums = async () => {
        const response = await fetch('/api/admin/albums', {
            headers: getAuthHeader()
        });
        const data = await response.json();
        setAlbums(data);
    };

    const createAlbum = async () => {
        await fetch('/api/admin/albums', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
                ...getAuthHeader()
            },
            body: JSON.stringify(newAlbum)
        });
        setNewAlbum({ title: '', category: '' });
        fetchAlbums();
    };

    return (
        <div>
            <div className="album-form">
                <h3>Créer un nouvel album</h3>
                <input 
                    type="text"
                    placeholder="Titre"
                    value={newAlbum.title}
                    onChange={(e) => setNewAlbum({...newAlbum, title: e.target.value})}
                />
                <input 
                    type="text"
                    placeholder="Catégorie"
                    value={newAlbum.category}
                    onChange={(e) => setNewAlbum({...newAlbum, category: e.target.value})}
                />
                <button onClick={createAlbum}>Créer</button>
            </div>

            <div className="album-list">
                {albums.map(album => (
                    <div key={album.id} className="album-card">
                        <h4>{album.title}</h4>
                        <p>{album.category}</p>
                        <p>{album.photos?.length || 0} photos</p>
                        <button onClick={() => setSelectedAlbum(album)}>
                            Ajouter des photos
                        </button>
                    </div>
                ))}
            </div>

            {selectedAlbum && (
                <PhotoUploader 
                    album={selectedAlbum} 
                    onClose={() => setSelectedAlbum(null)} 
                    onUploadSuccess={fetchAlbums}
                />
            )}
        </div>
    );
};

export default AlbumManager;