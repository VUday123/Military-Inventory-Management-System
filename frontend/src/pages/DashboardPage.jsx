import React, { useEffect, useMemo, useState } from 'react';
import Navigation from '../components/Navigation';
import Chatbot from '../components/Chatbot';

function DashboardPage() {
  const [user, setUser] = useState(null);

  useEffect(() => {
    const savedUser = localStorage.getItem('military-user');
    if (!savedUser) {
      return;
    }

    try {
      const parsedUser = JSON.parse(savedUser);
      if (parsedUser?.username && parsedUser?.password) {
        setUser(parsedUser);
      }
    } catch (err) {
      console.error('Unable to parse saved user from localStorage:', err);
      localStorage.removeItem('military-user');
    }
  }, []);

  const isSoldierView = (user?.role || '').toLowerCase().includes('soldier') && !(user?.role || '').toLowerCase().includes('officer');
  const visibleAccounts = useMemo(() => user?.accounts || [], [user]);

  const officerCounts = useMemo(() => {
    const counts = { logistics: 0, maintenance: 0, otherOfficers: 0, total: 0 };
    visibleAccounts.forEach((account) => {
      const rank = account.rank?.toLowerCase() || '';
      if (rank.includes('logistics officer')) counts.logistics += 1;
      else if (rank.includes('maintenance officer')) counts.maintenance += 1;
      else if (rank.includes('officer')) counts.otherOfficers += 1;
      if (account.rank) counts.total += 1;
    });
    return counts;
  }, [visibleAccounts]);

  const stats = useMemo(() => [
    { title: 'Your Rank', value: user?.role || 'Unknown' },
    ...(isSoldierView
      ? [{ title: 'Assigned Accounts', value: visibleAccounts.length }]
      : [
          { title: 'Visible Officers', value: officerCounts.total },
          { title: 'Logistics Officers', value: officerCounts.logistics },
          { title: 'Maintenance Officers', value: officerCounts.maintenance }
        ])
  ], [user, officerCounts, isSoldierView, visibleAccounts.length]);

  if (!user) {
    return <div className="dashboard"><h1>Please log in first.</h1></div>;
  }

  return (
    <>
      <Navigation />
      <div className="dashboard">
      <div className="site-header">
        <div className="badge">MIL-OPS</div>
        <h1>Command Dashboard</h1>
      </div>
      <p className="subtitle">Logged in as <strong>{user.personnelId || user.username}</strong> · <strong>{user.role || 'Unknown role'}</strong></p>

      <div className="stats-grid">
        {stats.map((item) => (
          <div className="stat-card" key={item.title}>
            <h3>{item.title}</h3>
            <p>{item.value}</p>
          </div>
        ))}
      </div>

      {!isSoldierView ? (
        <div className="panel officer-summary">
          <h2>Officer Headcount</h2>
          <div className="summary-grid">
            <div className="summary-card">
              <span>Logistics Officers</span>
              <strong>{officerCounts.logistics}</strong>
            </div>
            <div className="summary-card">
              <span>Maintenance Officers</span>
              <strong>{officerCounts.maintenance}</strong>
            </div>
            <div className="summary-card">
              <span>Other Officers</span>
              <strong>{officerCounts.otherOfficers}</strong>
            </div>
          </div>
        </div>
      ) : null}

      {/* Officer & Base Station Inventory moved to its own page. See SoldiersPage for inventory listing. */}
      </div>
      <Chatbot user={user} />
    </>
  );
}

export default DashboardPage;
