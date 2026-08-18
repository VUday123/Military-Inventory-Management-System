import React from 'react';
import { describe, it, expect, beforeEach } from 'vitest';
import { MemoryRouter } from 'react-router-dom';
import { render, screen } from '@testing-library/react';
import App from './App';

describe('App routing', () => {
  beforeEach(() => {
    localStorage.clear();
  });

  it('redirects unauthenticated users to login', () => {
    render(
      <MemoryRouter initialEntries={['/dashboard']}>
        <App />
      </MemoryRouter>
    );

    expect(screen.getByText(/military logistics login/i)).toBeInTheDocument();
  });

  it('allows authenticated users to reach dashboard', () => {
    localStorage.setItem('military-user', JSON.stringify({ username: 'super-admin', password: 'secret', accounts: [{ username: 'super-admin', rank: 'Super Administrator', post: 'HQ', inventory: [] }] }));

    render(
      <MemoryRouter initialEntries={['/dashboard']}>
        <App />
      </MemoryRouter>
    );

    expect(screen.getByText(/command dashboard/i)).toBeInTheDocument();
  });
});
