import React from 'react';
import { describe, it, expect, vi, beforeEach } from 'vitest';
import { render, screen } from '@testing-library/react';
import DashboardPage from '../DashboardPage';

vi.mock('../../components/Navigation', () => ({
  default: () => <div data-testid="navigation-mock">Navigation</div>
}));

vi.mock('../../components/Chatbot', () => ({
  default: () => <div data-testid="chatbot-mock">Chatbot</div>
}));

describe('DashboardPage', () => {
  beforeEach(() => {
    localStorage.clear();
  });

  it('renders the dashboard summary and visible accounts', async () => {
    localStorage.setItem(
      'military-user',
      JSON.stringify({
        username: 'super-admin',
        personnelId: 'PERS-SUPER-ADMIN',
        password: 'secret',
        role: 'SUPER ADMINISTRATOR',
        accounts: [
          { personnelId: 'PERS-SUPER-ADMIN', username: 'super-admin', rank: 'Super Administrator', post: 'HQ', inventory: ['Key card'] }
        ]
      })
    );

    render(<DashboardPage />);

    expect(screen.getByTestId('navigation-mock')).toBeInTheDocument();
    expect(await screen.findByText(/command dashboard/i)).toBeInTheDocument();
    expect(screen.getByText('PERS-SUPER-ADMIN', { selector: 'p.subtitle strong' })).toBeInTheDocument();
    expect(screen.getByText('SUPER ADMINISTRATOR', { selector: 'p.subtitle strong' })).toBeInTheDocument();
    expect(screen.getByTestId('chatbot-mock')).toBeInTheDocument();
  });

  it('shows only the authenticated soldier inventory for soldier sessions', async () => {
    localStorage.setItem(
      'military-user',
      JSON.stringify({
        username: 'soldier-1',
        personnelId: 'PERS-SOLDIER-1',
        password: 'secret',
        role: 'SOLDIER',
        accounts: [
          { personnelId: 'PERS-SOLDIER-1', username: 'soldier-1', rank: 'Soldier', post: 'Forward Outpost', inventory: ['Rifle', 'Kit'] },
          { personnelId: 'PERS-SOLDIER-2', username: 'soldier-2', rank: 'Soldier', post: 'Forward Outpost', inventory: ['Ammo'] }
        ]
      })
    );

    render(<DashboardPage />);

    // Inventory moved to separate page; dashboard should not show soldier inventory
    expect(screen.queryByText(/soldier inventory/i)).not.toBeInTheDocument();
    expect(screen.queryByLabelText(/choose officer/i)).not.toBeInTheDocument();
    expect(screen.queryByText(/officer headcount/i)).not.toBeInTheDocument();
    expect(screen.queryByText('Rifle')).not.toBeInTheDocument();
    expect(screen.queryByText('Kit')).not.toBeInTheDocument();
  });
});
