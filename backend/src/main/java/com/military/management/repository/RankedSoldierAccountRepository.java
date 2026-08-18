package com.military.management.repository;

import com.military.management.model.RankedSoldierAccountEntity;

import java.util.List;
import java.util.Optional;

public interface RankedSoldierAccountRepository {
    List<RankedSoldierAccountEntity> findAll();

    Optional<RankedSoldierAccountEntity> findByUsername(String username);

    void saveAll(List<RankedSoldierAccountEntity> accounts);
    
    void save(RankedSoldierAccountEntity account);
}
