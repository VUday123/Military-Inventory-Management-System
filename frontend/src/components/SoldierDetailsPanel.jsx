import React, { useState, useEffect } from 'react';
import { getEquipmentBySoldier } from '../services/api';

function SoldierDetailsPanel({ soldier }) {
  const [equipment, setEquipment] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  useEffect(() => {
    loadEquipment();
  }, [soldier.id]);

  const loadEquipment = async () => {
    try {
      setLoading(true);
      const response = await getEquipmentBySoldier(soldier.id);
      setEquipment(response.data);
    } catch (err) {
      setError('Failed to load equipment: ' + err.message);
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="soldier-details-panel">
      <h2>{soldier.name}</h2>
      <div className="soldier-info">
        <p><strong>Rank:</strong> {soldier.rank}</p>
        <p><strong>Personnel ID:</strong> {soldier.soldierId}</p>
        <p><strong>Unit:</strong> {soldier.unit}</p>
        <p><strong>Status:</strong> {soldier.deploymentStatus}</p>
      </div>

      {loading && <p>Loading equipment...</p>}
      {error && <p className="error">{error}</p>}

      {!loading && equipment && (
        <div className="equipment-section">
          {/* Weapons */}
          <div className="equipment-category">
            <h3>Weapons & Ammunition</h3>
            {equipment.weapons && equipment.weapons.length > 0 ? (
              <div className="equipment-list">
                {equipment.weapons.map((weapon) => (
                  <div key={weapon.id} className="equipment-item weapon-item">
                    <p><strong>Gun Type:</strong> {weapon.gunType}</p>
                    <p><strong>Model:</strong> {weapon.gunModel}</p>
                    <p><strong>Bullets:</strong> {weapon.bulletCount}</p>
                    <p><strong>Caliber:</strong> {weapon.calliber}</p>
                    <p><strong>Condition:</strong> <span className="status">{weapon.condition}</span></p>
                  </div>
                ))}
              </div>
            ) : (
              <p className="no-equipment">No weapons assigned</p>
            )}
          </div>

          {/* Grenades */}
          <div className="equipment-category">
            <h3>Grenades</h3>
            {equipment.grenades && equipment.grenades.length > 0 ? (
              <div className="equipment-list">
                {equipment.grenades.map((grenade) => (
                  <div key={grenade.id} className="equipment-item grenade-item">
                    <p><strong>Type:</strong> {grenade.grenadeType}</p>
                    <p><strong>Sub-Type:</strong> {grenade.grenadeSubType}</p>
                    <p><strong>Quantity:</strong> {grenade.quantity}</p>
                    <p><strong>Fuse:</strong> {grenade.fuse}</p>
                    <p><strong>Condition:</strong> <span className="status">{grenade.condition}</span></p>
                  </div>
                ))}
              </div>
            ) : (
              <p className="no-equipment">No grenades assigned</p>
            )}
          </div>

          {/* Vests */}
          <div className="equipment-category">
            <h3>Protective Gear (Vests)</h3>
            {equipment.vests && equipment.vests.length > 0 ? (
              <div className="equipment-list">
                {equipment.vests.map((vest) => (
                  <div key={vest.id} className="equipment-item vest-item">
                    <p><strong>Type:</strong> {vest.vestType}</p>
                    <p><strong>Protection Level:</strong> {vest.protectionLevel}</p>
                    <p><strong>Color:</strong> {vest.color}</p>
                    <p><strong>Size:</strong> {vest.size}</p>
                    <p><strong>Condition:</strong> <span className="status">{vest.condition}</span></p>
                  </div>
                ))}
              </div>
            ) : (
              <p className="no-equipment">No vests assigned</p>
            )}
          </div>

          {/* Medical Kits */}
          <div className="equipment-category">
            <h3>Medical Kits</h3>
            {equipment.medicalKits && equipment.medicalKits.length > 0 ? (
              <div className="equipment-list">
                {equipment.medicalKits.map((kit) => (
                  <div key={kit.id} className="equipment-item medical-kit-item">
                    <p><strong>Type:</strong> {kit.kitType}</p>
                    <p><strong>Name:</strong> {kit.kitName}</p>
                    <p><strong>Quantity:</strong> {kit.quantity}</p>
                    <p><strong>Condition:</strong> <span className="status">{kit.condition}</span></p>
                  </div>
                ))}
              </div>
            ) : (
              <p className="no-equipment">No medical kits assigned</p>
            )}
          </div>
        </div>
      )}
    </div>
  );
}

export default SoldierDetailsPanel;
