package com.military.management.repository;

import com.military.management.model.Grenade;
import com.military.management.model.Soldier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface GrenadeRepository extends JpaRepository<Grenade, Long> {
    List<Grenade> findBySoldier(Soldier soldier);
}
