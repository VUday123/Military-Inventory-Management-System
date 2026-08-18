package com.military.management.repository;

import com.military.management.model.Vest;
import com.military.management.model.Soldier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface VestRepository extends JpaRepository<Vest, Long> {
    List<Vest> findBySoldier(Soldier soldier);
}
