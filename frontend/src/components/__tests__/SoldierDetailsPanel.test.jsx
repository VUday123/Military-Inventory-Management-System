import React from 'react';
import { describe, it, expect, vi, beforeEach } from 'vitest';
import { render, screen, waitFor } from '@testing-library/react';
import SoldierDetailsPanel from '../SoldierDetailsPanel';

vi.mock('../../services/api', () => ({
  getEquipmentBySoldier: vi.fn().mockResolvedValue({
    data: {
      weapons: [
        { id: 1, gunType: 'Rifle', gunModel: 'M4', bulletCount: 240, calliber: '5.56mm', condition: 'OPERATIONAL' }
      ],
      grenades: [
        { id: 2, grenadeType: 'Frag', grenadeSubType: 'M67', quantity: 4, fuse: '4 sec', condition: 'SAFE' }
      ],
      vests: [
        { id: 3, vestType: 'Body Armor', protectionLevel: 'Level III', color: 'Tan', size: 'Large', condition: 'OPERATIONAL' }
      ]
    }
  })
}));

describe('SoldierDetailsPanel', () => {
  beforeEach(() => {
    vi.clearAllMocks();
  });

  it('renders all equipment categories for a soldier', async () => {
    render(
      <SoldierDetailsPanel
        soldier={{ id: 1, name: 'John Carter', rank: 'Captain', soldierId: 'SOL001', unit: 'Alpha', deploymentStatus: 'ACTIVE' }}
      />
    );

    await waitFor(() => expect(screen.getByText(/Weapons & Ammunition/i)).toBeInTheDocument());
    expect(screen.getByText(/Personnel ID/i)).toBeInTheDocument();
    expect(screen.getByText(/Frag/i)).toBeInTheDocument();
    expect(screen.getByText(/Body Armor/i)).toBeInTheDocument();
  });
});
