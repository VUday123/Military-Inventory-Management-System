package com.military.management.repository;

import com.military.management.model.RankedSoldierAccountEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface JpaRankedSoldierAccountRepository extends JpaRepository<RankedSoldierAccountEntity, Long> {
    Optional<RankedSoldierAccountEntity> findByUsername(String username);
}
