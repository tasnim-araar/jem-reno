import { createContext, useContext, useState, useEffect } from 'react';

export const AuthContext = createContext();

// Export nommé explicite
export const useAuth = () => useContext(AuthContext);

export const AuthProvider = ({ children }) => {
    const [currentUser, setCurrentUser] = useState(null);
    const [loading, setLoading] = useState(true);

    useEffect(() => {
        const auth = localStorage.getItem('auth');
        if (auth) {
            setCurrentUser({ username: 'admin' });
        }
        setLoading(false);
    }, []);

    const login = async (username, password) => {
        const token = btoa(`${username}:${password}`);
        localStorage.setItem('auth', token);
        setCurrentUser({ username });
    };

    const logout = () => {
        localStorage.removeItem('auth');
        setCurrentUser(null);
    };

    const getAuthHeader = () => {
        const token = localStorage.getItem('auth');
        return token ? { 'Authorization': `Basic ${token}` } : {};
    };

    const value = {
        currentUser,
        login,
        logout,
        getAuthHeader
    };

    return (
        <AuthContext.Provider value={value}>
            {!loading && children}
        </AuthContext.Provider>
    );
};