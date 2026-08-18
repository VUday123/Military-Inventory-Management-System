import React, { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { loginAndFetchVisibleAccounts } from '../services/api';

function LoginPage() {
  const navigate = useNavigate();
  const [username, setUsername] = useState('');
  const [password, setPassword] = useState('');
  const [error, setError] = useState('');
  const [loading, setLoading] = useState(false);

  const handleLogin = async (e) => {
    e.preventDefault();
    setLoading(true);
    setError('');

    try {
      const loginResponse = await loginAndFetchVisibleAccounts(username, password);
      const accounts = loginResponse.accounts || [];
      if (accounts && accounts.length > 0) {
        const authenticatedUser = {
          personnelId: loginResponse.personnelId || accounts[0]?.personnelId || '',
          username,
          password,
          role: loginResponse.role || accounts[0]?.rank || 'UNKNOWN',
          authorities: loginResponse.authorities || [],
          accounts,
          loginTime: new Date().toISOString()
        };
        localStorage.setItem('military-user', JSON.stringify(authenticatedUser));
        navigate('/dashboard');
      } else {
        setError('Invalid credentials or no access to assigned soldiers.');
      }
    } catch (err) {
      setError(`Login failed: ${err.response?.data?.message || err.message}`);
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="auth-container">
      <form className="auth-card" onSubmit={handleLogin}>
        <h2>Military Logistics Login</h2>
        <label htmlFor="login-username">Username</label>
        <input id="login-username" type="text" value={username} onChange={(e) => setUsername(e.target.value)} placeholder="Enter your username" />
        <label htmlFor="login-password">Password</label>
        <input id="login-password" type="password" value={password} onChange={(e) => setPassword(e.target.value)} placeholder="Enter your password" />
        {error ? <p className="error-text">{error}</p> : null}
        <button type="submit" disabled={loading}>{loading ? 'Signing in...' : 'Login'}</button>
      </form>
    </div>
  );
}

export default LoginPage;
