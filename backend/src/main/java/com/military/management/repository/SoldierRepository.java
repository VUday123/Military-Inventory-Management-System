package com.military.management.repository;

import com.military.management.model.Soldier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SoldierRepository extends JpaRepository<Soldier, Long> {
    Soldier findBySoldierId(String soldierId);
}
