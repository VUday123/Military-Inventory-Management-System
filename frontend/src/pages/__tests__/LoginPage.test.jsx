import React from 'react';
import { describe, it, expect, vi, beforeEach } from 'vitest';
import { MemoryRouter } from 'react-router-dom';
import { render, screen, waitFor } from '@testing-library/react';
import userEvent from '@testing-library/user-event';
import LoginPage from '../LoginPage';

const navigateMock = vi.fn();

vi.mock('react-router-dom', async () => {
  const actual = await vi.importActual('react-router-dom');
  return {
    ...actual,
    useNavigate: () => navigateMock
  };
});

vi.mock('../../services/api', () => ({
  loginAndFetchVisibleAccounts: vi.fn().mockResolvedValue({
    personnelId: 'PERS-SOLDIER-1',
    username: 'super-admin',
    role: 'SUPER ADMINISTRATOR',
    authorities: ['ROLE_SUPER_ADMINISTRATOR'],
    accounts: [
      { username: 'super-admin', rank: 'Super Administrator', post: 'HQ', inventory: ['Key card'] }
    ]
  })
}));

describe('LoginPage', () => {
  beforeEach(() => {
    navigateMock.mockReset();
    localStorage.clear();
  });

  it('stores session data and navigates after successful login', async () => {
    render(
      <MemoryRouter>
        <LoginPage />
      </MemoryRouter>
    );

    await userEvent.type(screen.getByLabelText(/username/i), 'soldier-1');
    await userEvent.type(screen.getByLabelText(/password/i), 'soldier123');
    await userEvent.click(screen.getByRole('button', { name: /login/i }));

    await waitFor(() => expect(navigateMock).toHaveBeenCalledWith('/dashboard'));
    expect(localStorage.getItem('military-user')).toContain('soldier-1');
    expect(localStorage.getItem('military-user')).toContain('PERS-SOLDIER-1');
  });
});
