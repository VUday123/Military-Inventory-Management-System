package com.military.management.repository;

import com.military.management.model.MedicalKit;
import com.military.management.model.Soldier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MedicalKitRepository extends JpaRepository<MedicalKit, Long> {
    List<MedicalKit> findBySoldier(Soldier soldier);
}
