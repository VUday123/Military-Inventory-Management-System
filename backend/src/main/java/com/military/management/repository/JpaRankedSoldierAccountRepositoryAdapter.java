package com.military.management.repository;

import com.military.management.model.RankedSoldierAccountEntity;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@Primary
public class JpaRankedSoldierAccountRepositoryAdapter implements RankedSoldierAccountRepository {

    private final JpaRankedSoldierAccountRepository delegate;

    public JpaRankedSoldierAccountRepositoryAdapter(JpaRankedSoldierAccountRepository delegate) {
        this.delegate = delegate;
    }

    @Override
    public List<RankedSoldierAccountEntity> findAll() {
        return delegate.findAll();
    }

    @Override
    public Optional<RankedSoldierAccountEntity> findByUsername(String username) {
        return delegate.findByUsername(username);
    }

    @Override
    public void saveAll(List<RankedSoldierAccountEntity> accounts) {
        delegate.deleteAll();
        if (accounts != null && !accounts.isEmpty()) {
            delegate.saveAll(accounts);
        }
    }

    @Override
    public void save(RankedSoldierAccountEntity account) {
        if (account != null) {
            delegate.save(account);
        }
    }
}
