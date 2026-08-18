package com.military.management.config;

import com.military.management.model.Soldier;
import com.military.management.model.Weapon;
import com.military.management.model.Grenade;
import com.military.management.model.Vest;
import com.military.management.model.MedicalKit;
import com.military.management.repository.SoldierRepository;
import com.military.management.repository.WeaponRepository;
import com.military.management.repository.GrenadeRepository;
import com.military.management.repository.VestRepository;
import com.military.management.repository.MedicalKitRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;
import java.util.Random;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initializeData(
            SoldierRepository soldierRepository,
            WeaponRepository weaponRepository,
            GrenadeRepository grenadeRepository,
            VestRepository vestRepository,
            MedicalKitRepository medicalKitRepository) {

        Random random = new Random(24317);

        return args -> {
            // Only initialize if no soldiers exist
            if (soldierRepository.findAll().isEmpty()) {
                // Create sample soldiers
                Soldier soldier1 = new Soldier("SOL001", "Captain James Miller", "Captain", "Alpha Company");
                Soldier soldier2 = new Soldier("SOL002", "Sergeant Sarah Johnson", "Sergeant", "Bravo Company");
                Soldier soldier3 = new Soldier("SOL003", "Private David Lee", "Private", "Alpha Company");

                soldierRepository.save(soldier1);
                soldierRepository.save(soldier2);
                soldierRepository.save(soldier3);

                seedEquipmentForSoldier(soldier1, weaponRepository, grenadeRepository, vestRepository, medicalKitRepository, random);
                seedEquipmentForSoldier(soldier2, weaponRepository, grenadeRepository, vestRepository, medicalKitRepository, random);
                seedEquipmentForSoldier(soldier3, weaponRepository, grenadeRepository, vestRepository, medicalKitRepository, random);

                System.out.println("✓ Sample military personnel and equipment initialized successfully!");
            }
        };
    }

            private void seedEquipmentForSoldier(
                    Soldier soldier,
                    WeaponRepository weaponRepository,
                    GrenadeRepository grenadeRepository,
                    VestRepository vestRepository,
                    MedicalKitRepository medicalKitRepository,
                    Random random) {

                List<Weapon> weapons = List.of(
                        new Weapon(soldier, "Rifle", random.nextBoolean() ? "M4 Carbine" : "M16A4", 180 + random.nextInt(81), "5.56mm")
                );
                List<Grenade> grenades = List.of(
                        new Grenade(soldier, random.nextBoolean() ? "Fragmentation" : "Smoke", random.nextBoolean() ? "M67" : "M18", 1 + random.nextInt(4), random.nextBoolean() ? "4 second" : "Delayed")
                );
                List<Vest> vests = List.of(
                        new Vest(soldier, "Body Armor", random.nextBoolean() ? "Level III" : "Level II", "Tan", random.nextBoolean() ? "Large" : "Medium")
                );
                List<MedicalKit> kits = List.of(
                        new MedicalKit(soldier, random.nextBoolean() ? "First Aid Kit" : "Medical Kit", random.nextBoolean() ? "Standard IFAK" : "Enhanced Combat IFAK", 1)
                );

                if (weapons != null) weaponRepository.saveAll(weapons);
                if (grenades != null) grenadeRepository.saveAll(grenades);
                if (vests != null) vestRepository.saveAll(vests);
                if (kits != null) medicalKitRepository.saveAll(kits);
            }
}
