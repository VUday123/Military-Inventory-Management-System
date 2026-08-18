import React from 'react';
import { describe, it, expect, vi, beforeEach } from 'vitest';
import { render, screen } from '@testing-library/react';
import SoldiersPage from '../SoldiersPage';
import * as api from '../../services/api';

vi.mock('../../components/Navigation', () => ({
  default: () => <div data-testid="navigation-mock">Navigation</div>
}));

vi.mock('../../components/Chatbot', () => ({
  default: () => <div data-testid="chatbot-mock">Chatbot</div>
}));

describe('SoldiersPage', () => {
  beforeEach(() => {
    localStorage.clear();
    vi.restoreAllMocks();
  });

  it('shows only the logged-in soldier\'s own inventory, not other soldiers', async () => {
    localStorage.setItem(
      'military-user',
      JSON.stringify({
        username: 'soldier-7',
        password: 'secret',
        role: 'SOLDIER',
        accounts: []
      })
    );

    vi.spyOn(api, 'getMyRankedAccount').mockResolvedValue({
      personnelId: 'PERS-SOLDIER-7',
      username: 'soldier-7',
      rank: 'SOLDIER',
      post: 'Forward Outpost #7',
      inventory: ['M4 Rifle x1', 'Body armor']
    });

    render(<SoldiersPage />);

    expect(screen.getByTestId('navigation-mock')).toBeInTheDocument();
    expect(screen.getByText(/my inventory/i)).toBeInTheDocument();

    expect(await screen.findByText('PERS-SOLDIER-7')).toBeInTheDocument();
    expect(await screen.findByText('M4 Rifle x1', { exact: false })).toBeInTheDocument();

    // Nothing belonging to another soldier should be rendered
    expect(screen.queryByText(/Captain James Miller/i)).not.toBeInTheDocument();
    expect(screen.queryByText(/Sergeant Sarah Johnson/i)).not.toBeInTheDocument();
    expect(screen.queryByText(/choose someone to manage/i)).not.toBeInTheDocument();
  });
});
