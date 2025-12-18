import { useState } from 'react';
import { useAuth } from '../context/AuthContext';

const PhotoUploader = ({ album, onClose, onUploadSuccess }) => {
    const [files, setFiles] = useState([]);
    const [isUploading, setIsUploading] = useState(false);
    const { getAuthHeader } = useAuth();

    const handleFileChange = (e) => {
        setFiles([...e.target.files]);
    };

    const uploadPhotos = async () => {
        setIsUploading(true);
        
        const formData = new FormData();
        files.forEach(file => {
            formData.append('files', file);
        });

        try {
            const response = await fetch(`/api/admin/albums/${album.id}/photos`, {
                method: 'POST',
                body: formData,
                headers: getAuthHeader()
            });

            if (response.ok) {
                onUploadSuccess();
                onClose();
            }
        } catch (error) {
            console.error("Erreur lors de l'upload:", error);
        } finally {
            setIsUploading(false);
        }
    };

    return (
        <div className="photo-upload-modal">
            <h3>Ajouter des photos à {album.title}</h3>
            
            <input 
                type="file"
                multiple
                accept="image/*"
                onChange={handleFileChange}
            />
            
            <div className="preview-grid">
                {files.map((file, index) => (
                    <img 
                        key={index}
                        src={URL.createObjectURL(file)}
                        alt={`Preview ${index}`}
                        style={{ width: 100, height: 100, objectFit: 'cover' }}
                        onLoad={() => URL.revokeObjectURL(file)} // Libérer la mémoire
                    />
                ))}
            </div>
            
            <div className="actions">
                <button onClick={onClose}>Annuler</button>
                <button 
                    onClick={uploadPhotos} 
                    disabled={files.length === 0 || isUploading}
                >
                    {isUploading ? 'Envoi en cours...' : `Envoyer ${files.length} photos`}
                </button>
            </div>
        </div>
    );
};

export default PhotoUploader;