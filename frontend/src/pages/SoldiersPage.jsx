import React, { useMemo, useEffect, useState } from 'react';
import Navigation from '../components/Navigation';
import Chatbot from '../components/Chatbot';
import { getMyRankedAccount, addRankedInventoryItem, removeRankedInventoryItem, getVisibleRankedAccounts } from '../services/api';

function SoldiersPage() {
  const saved = localStorage.getItem('military-user');
  const user = useMemo(() => {
    if (!saved) return null;
    try {
      return JSON.parse(saved);
    } catch (e) {
      return null;
    }
  }, [saved]);

  const isOfficer = (user?.role || '').toLowerCase().includes('officer');

  const [loggedInAccount, setLoggedInAccount] = useState(null);
  const [loadingAccount, setLoadingAccount] = useState(true);
  const [newItem, setNewItem] = useState('');
  const [saving, setSaving] = useState(false);

  // Officer-only: subordinates this account is permitted to manage
  const [subordinates, setSubordinates] = useState([]);
  const [managingUsername, setManagingUsername] = useState('');
  const [managingItem, setManagingItem] = useState('');
  const [managingSaving, setManagingSaving] = useState(false);

  const refreshOwnAccount = async () => {
    const account = await getMyRankedAccount();
    setLoggedInAccount(account);
    return account;
  };

  useEffect(() => {
    let mounted = true;

    const load = async () => {
      setLoadingAccount(true);
      const account = await refreshOwnAccount();
      if (!mounted) return;
      setLoadingAccount(false);

      if (isOfficer) {
        try {
          const resp = await getVisibleRankedAccounts();
          const others = (resp.data || []).filter((a) => a.username !== account?.username);
          if (mounted) setSubordinates(others);
        } catch (e) {
          console.error('failed fetching subordinate accounts', e);
        }
      }
    };

    load();
    return () => { mounted = false; };
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, [isOfficer]);

  const managingAccount = subordinates.find((a) => a.username === managingUsername) || null;

  const refreshSubordinates = async () => {
    if (!isOfficer) return;
    try {
      const resp = await getVisibleRankedAccounts();
      setSubordinates((resp.data || []).filter((a) => a.username !== loggedInAccount?.username));
    } catch (e) {
      console.error('failed refreshing subordinate accounts', e);
    }
  };

  const handleAddOwnItem = async () => {
    if (!newItem.trim() || !loggedInAccount) return;
    setSaving(true);
    try {
      await addRankedInventoryItem(loggedInAccount.username, newItem.trim());
      await refreshOwnAccount();
      setNewItem('');
    } catch (e) {
      console.error('add item failed', e);
    } finally {
      setSaving(false);
    }
  };

  const handleRemoveOwnItem = async (item) => {
    if (!loggedInAccount) return;
    setSaving(true);
    try {
      await removeRankedInventoryItem(loggedInAccount.username, item);
      await refreshOwnAccount();
    } catch (e) {
      console.error('remove item failed', e);
    } finally {
      setSaving(false);
    }
  };

  const handleAddManagedItem = async () => {
    if (!managingItem.trim() || !managingAccount) return;
    setManagingSaving(true);
    try {
      await addRankedInventoryItem(managingAccount.username, managingItem.trim());
      await refreshSubordinates();
      setManagingItem('');
    } catch (e) {
      console.error('add item failed', e);
    } finally {
      setManagingSaving(false);
    }
  };

  const handleRemoveManagedItem = async (item) => {
    if (!managingAccount) return;
    setManagingSaving(true);
    try {
      await removeRankedInventoryItem(managingAccount.username, item);
      await refreshSubordinates();
    } catch (e) {
      console.error('remove item failed', e);
    } finally {
      setManagingSaving(false);
    }
  };

  return (
    <>
      <Navigation />
      <div className="soldiers-page">
        <div className="page-heading">
          <h1>My Inventory</h1>
          <p className="panel-note">Equipment and gear assigned to your account only.</p>
        </div>

        {loadingAccount ? (
          <p>Loading your inventory...</p>
        ) : loggedInAccount ? (
          <div className="panel my-inventory-panel">
            <div className="visible-card-header">
              <div>
                <h2>{loggedInAccount.personnelId || loggedInAccount.username}</h2>
                <p className="small-text">{loggedInAccount.rank} · {loggedInAccount.post}</p>
              </div>
            </div>

            <h3>Assigned Inventory</h3>
            <ul className="inventory-list">
              {loggedInAccount.inventory && loggedInAccount.inventory.length > 0 ? (
                loggedInAccount.inventory.map((item, idx) => (
                  <li key={`own-inv-${idx}`}>
                    {item}{' '}
                    <button className="small" onClick={() => handleRemoveOwnItem(item)} disabled={saving}>
                      Remove
                    </button>
                  </li>
                ))
              ) : (
                <li>No inventory assigned.</li>
              )}
            </ul>
            <div className="inventory-edit">
              <input
                value={newItem}
                onChange={(e) => setNewItem(e.target.value)}
                placeholder="New item"
              />
              <button onClick={handleAddOwnItem} disabled={saving || !newItem.trim()}>
                Add
              </button>
            </div>
          </div>
        ) : (
          <p>No account found for the current login.</p>
        )}

        {isOfficer && subordinates.length > 0 && (
          <div className="panel manage-subordinates-panel">
            <h2>Manage Subordinate Inventory</h2>
            <p className="panel-note">
              As an officer you can additionally view and adjust inventory for personnel under your command.
            </p>
            <label className="visible-select-label" htmlFor="account-select">Select personnel:</label>
            <select
              id="account-select"
              className="visible-select"
              value={managingUsername}
              onChange={(e) => setManagingUsername(e.target.value)}
            >
              <option value="">— Choose someone to manage —</option>
              {subordinates.map((acc) => (
                <option key={acc.username} value={acc.username}>
                  {acc.personnelId || acc.username} · {acc.rank}
                </option>
              ))}
            </select>

            {managingAccount && (
              <div>
                <h3>{managingAccount.personnelId || managingAccount.username}'s Inventory</h3>
                <ul className="inventory-list">
                  {managingAccount.inventory && managingAccount.inventory.length > 0 ? (
                    managingAccount.inventory.map((item, idx) => (
                      <li key={`managed-inv-${idx}`}>
                        {item}{' '}
                        <button className="small" onClick={() => handleRemoveManagedItem(item)} disabled={managingSaving}>
                          Remove
                        </button>
                      </li>
                    ))
                  ) : (
                    <li>No inventory assigned.</li>
                  )}
                </ul>
                <div className="inventory-edit">
                  <input
                    value={managingItem}
                    onChange={(e) => setManagingItem(e.target.value)}
                    placeholder="New item"
                  />
                  <button onClick={handleAddManagedItem} disabled={managingSaving || !managingItem.trim()}>
                    Add
                  </button>
                </div>
              </div>
            )}
          </div>
        )}
      </div>
      <Chatbot user={user} />
    </>
  );
}

export default SoldiersPage;
