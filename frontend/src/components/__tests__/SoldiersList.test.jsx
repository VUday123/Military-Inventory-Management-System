import React from 'react';
import { describe, it, expect, vi, beforeEach } from 'vitest';
import { render, screen, waitFor } from '@testing-library/react';
import userEvent from '@testing-library/user-event';
import SoldiersList from '../SoldiersList';

vi.mock('../../services/api', () => ({
  getSoldiers: vi.fn().mockResolvedValue({
    data: [
      { id: 1, soldierId: 'SOL001', name: 'John Carter', rank: 'Captain' }
    ]
  }),
  getEquipmentBySoldier: vi.fn().mockResolvedValue({
    data: {
      weapons: [],
      grenades: [],
      vests: []
    }
  })
}));

describe('SoldiersList', () => {
  beforeEach(() => {
    vi.clearAllMocks();
  });

  it('renders soldiers and shows selected soldier details placeholder', async () => {
    render(<SoldiersList />);

    expect(screen.getByText(/loading soldiers/i)).toBeInTheDocument();

    await waitFor(() => expect(screen.getByText('John Carter')).toBeInTheDocument());

    await userEvent.click(screen.getByText('John Carter'));
    expect(screen.getByText(/Weapons & Ammunition/i)).toBeInTheDocument();
    expect(screen.getByText(/No weapons assigned/i)).toBeInTheDocument();
  });
});
