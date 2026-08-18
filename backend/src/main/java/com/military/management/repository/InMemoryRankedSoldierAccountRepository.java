package com.military.management.repository;

import com.military.management.model.RankedSoldierAccountEntity;
import org.springframework.stereotype.Repository;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class InMemoryRankedSoldierAccountRepository implements RankedSoldierAccountRepository {
    private final Map<String, RankedSoldierAccountEntity> accountsByUsername = new LinkedHashMap<>();

    @Override
    public List<RankedSoldierAccountEntity> findAll() {
        return List.copyOf(accountsByUsername.values());
    }

    @Override
    public Optional<RankedSoldierAccountEntity> findByUsername(String username) {
        return Optional.ofNullable(accountsByUsername.get(username));
    }

    @Override
    public void saveAll(List<RankedSoldierAccountEntity> accounts) {
        accountsByUsername.clear();
        accounts.forEach(account -> accountsByUsername.put(account.getUsername(), account));
    }

    @Override
    public void save(RankedSoldierAccountEntity account) {
        if (account != null && account.getUsername() != null) {
            accountsByUsername.put(account.getUsername(), account);
        }
    }
}
