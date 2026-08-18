import React from 'react';
import { Routes, Route, Navigate } from 'react-router-dom';
import LoginPage from './pages/LoginPage';
import DashboardPage from './pages/DashboardPage';
import SoldiersPage from './pages/SoldiersPage';

function App() {
  const isAuthenticated = (() => {
    const stored = localStorage.getItem('military-user');
    if (!stored) {
      return false;
    }
    try {
      const parsed = JSON.parse(stored);
      return Boolean(parsed?.username && parsed?.accounts);
    } catch (err) {
      console.error('Invalid stored user data, clearing stale auth state.', err);
      localStorage.removeItem('military-user');
      return false;
    }
  })();

  return (
    <Routes>
      <Route path="/login" element={<LoginPage />} />
      <Route path="/dashboard" element={isAuthenticated ? <DashboardPage /> : <Navigate to="/login" replace />} />
      <Route path="/soldiers" element={isAuthenticated ? <SoldiersPage /> : <Navigate to="/login" replace />} />
      <Route path="*" element={<Navigate to={isAuthenticated ? '/dashboard' : '/login'} replace />} />
    </Routes>
  );
}

export default App;
