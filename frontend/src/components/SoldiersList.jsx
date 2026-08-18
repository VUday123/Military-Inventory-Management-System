import React, { useState, useEffect } from 'react';
import { getSoldiers } from '../services/api';
import SoldierDetailsPanel from './SoldierDetailsPanel';

function SoldiersList() {
  const [soldiers, setSoldiers] = useState([]);
  const [selectedSoldier, setSelectedSoldier] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  useEffect(() => {
    loadSoldiers();
  }, []);

  const loadSoldiers = async () => {
    try {
      setLoading(true);
      const response = await getSoldiers();
      setSoldiers(response.data);
    } catch (err) {
      setError('Failed to load soldiers: ' + err.message);
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="soldiers-container">
      <div className="soldiers-list-panel">
        <h2>Soldiers</h2>
        {loading && <p>Loading soldiers...</p>}
        {error && <p className="error">{error}</p>}
        {!loading && (
          <div className="soldiers-list">
            {soldiers.length === 0 ? (
              <p>No soldiers found. Add a soldier to get started.</p>
            ) : (
              soldiers.map((soldier) => (
                <div
                  key={soldier.id}
                  className={`soldier-item ${selectedSoldier?.id === soldier.id ? 'active' : ''}`}
                  onClick={() => setSelectedSoldier(soldier)}
                >
                  <p className="soldier-name">{soldier.name}</p>
                  <p className="soldier-rank">{soldier.rank}</p>
                  <p className="soldier-id">Personnel ID: {soldier.soldierId}</p>
                </div>
              ))
            )}
          </div>
        )}
      </div>

      {selectedSoldier && <SoldierDetailsPanel soldier={selectedSoldier} />}
    </div>
  );
}

export default SoldiersList;
