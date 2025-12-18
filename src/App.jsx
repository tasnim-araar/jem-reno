import React from 'react';
import { Routes, Route } from 'react-router-dom';
import Navbar from './components/Navbar';
import Hero from './components/Hero';
import Services from './components/Services';
import About from './components/About';
import Contact from './components/Contact';
import Footer from './components/Footer';
import Login from './admin/Login';
import Dashboard from './admin/Dashboard';
import ProtectedRoute from './components/ProtectedRoute';
import './App.css';


function App() {
  return (
    <div className="App">
      <Navbar />
      <Routes>
        {/* Routes publiques */}
        <Route path="/" element={
          <>
            <Hero />
            <About />
            <Services />
           
            <Contact />
          </>
        } />
        
        {/* Admin routes */}
        <Route path="/admin/login" element={<Login />} />
        <Route path="/admin/dashboard" element={
          <ProtectedRoute>
            <Dashboard />
          </ProtectedRoute>
        } />
      </Routes>
      <Footer />
    </div>
  );
}

export default App;