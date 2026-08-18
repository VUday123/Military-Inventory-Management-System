import React from 'react';
import { useNavigate, useLocation } from 'react-router-dom';

function Navigation() {
  const navigate = useNavigate();
  const location = useLocation();

  const handleLogout = () => {
    localStorage.removeItem('military-user');
    navigate('/login');
  };

  const stored = localStorage.getItem('military-user');
  let isAuthenticated = false;
  try {
    const parsed = stored ? JSON.parse(stored) : null;
    isAuthenticated = Boolean(parsed?.username);
  } catch (e) {
    isAuthenticated = false;
  }

  const isActive = (path) => location.pathname === path;

  return (
    <nav className="navigation-bar">
      <div className="nav-brand" onClick={() => navigate(isAuthenticated ? '/dashboard' : '/login')}>
        <span className="nav-brand-icon" aria-hidden="true">⚔️</span>
        <h2>Military Logistics System</h2>
      </div>
      <div className="nav-links">
        <button
          onClick={() => navigate('/dashboard')}
          className={`nav-button ${isActive('/dashboard') ? 'active' : ''}`}
        >
          Dashboard
        </button>
        {isAuthenticated && (
          <button
            onClick={() => navigate('/soldiers')}
            className={`nav-button primary ${isActive('/soldiers') ? 'active' : ''}`}
          >
            My Inventory
          </button>
        )}
        <button onClick={handleLogout} className="nav-button logout">
          Logout
        </button>
      </div>
    </nav>
  );
}

export default Navigation;
