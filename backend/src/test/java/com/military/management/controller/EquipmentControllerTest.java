package com.military.management.controller;

import com.military.management.model.Soldier;
import com.military.management.model.Weapon;
import com.military.management.model.Grenade;
import com.military.management.model.Vest;
import com.military.management.model.MedicalKit;
import com.military.management.repository.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import org.hamcrest.Matchers;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

@SpringBootTest
@AutoConfigureMockMvc
public class EquipmentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private SoldierRepository soldierRepository;

    @Autowired
    private WeaponRepository weaponRepository;

    @Autowired
    private GrenadeRepository grenadeRepository;

    @Autowired
    private VestRepository vestRepository;

        @Autowired
        private MedicalKitRepository medicalKitRepository;

    private Soldier testSoldier;

    @BeforeEach
    public void setUp() {
        weaponRepository.deleteAll();
        grenadeRepository.deleteAll();
        vestRepository.deleteAll();
        medicalKitRepository.deleteAll();
        soldierRepository.deleteAll();

        testSoldier = new Soldier("TEST001", "Test Soldier", "Captain", "Test Unit");
        testSoldier = soldierRepository.save(testSoldier);
    }

    @Test
    public void testGetWeaponsBySoldier() throws Exception {
        Weapon weapon = new Weapon(testSoldier, "Rifle", "M4 Carbine", 240, "5.56mm");
        weaponRepository.save(weapon);

        mockMvc.perform(MockMvcRequestBuilders.get("/api/equipment/weapons/soldier/" + testSoldier.getId()))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$", Matchers.<Collection<?>>hasSize(1)))
                .andExpect(MockMvcResultMatchers.jsonPath("$[0].gunType").value("Rifle"))
                .andExpect(MockMvcResultMatchers.jsonPath("$[0].bulletCount").value(240));
    }

    @Test
    public void testAddWeapon() throws Exception {
        String weaponJson = String.format("""
                {
                  "soldier": {"id": %d},
                  "gunType": "Pistol",
                  "gunModel": "M9 Beretta",
                  "bulletCount": 32,
                  "caliber": "9mm"
                }
                """, testSoldier.getId());

        mockMvc.perform(MockMvcRequestBuilders.post("/api/equipment/weapons")
                .contentType(MediaType.APPLICATION_JSON)
                .content(weaponJson))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.gunType").value("Pistol"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.bulletCount").value(32));
    }

    @Test
    public void testGetGrenadesBySoldier() throws Exception {
        Grenade grenade = new Grenade(testSoldier, "Fragmentation", "M67", 4, "4 second");
        grenadeRepository.save(grenade);

        mockMvc.perform(MockMvcRequestBuilders.get("/api/equipment/grenades/soldier/" + testSoldier.getId()))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$", Matchers.hasSize(1)))
                .andExpect(MockMvcResultMatchers.jsonPath("$[0].grenadeType").value("Fragmentation"))
                .andExpect(MockMvcResultMatchers.jsonPath("$[0].quantity").value(4));
    }

    @Test
    public void testAddGrenade() throws Exception {
        String grenadeJson = String.format("""
                {
                  "soldier": {"id": %d},
                  "grenadeType": "Smoke",
                  "grenadeSubType": "M18",
                  "quantity": 2,
                  "fuse": "Delayed"
                }
                """, testSoldier.getId());

        mockMvc.perform(MockMvcRequestBuilders.post("/api/equipment/grenades")
                .contentType(MediaType.APPLICATION_JSON)
                .content(grenadeJson))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.grenadeType").value("Smoke"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.quantity").value(2));
    }

    @Test
    public void testGetVestsBySoldier() throws Exception {
        Vest vest = new Vest(testSoldier, "Body Armor", "Level III", "Tan", "Large");
        vestRepository.save(vest);

        mockMvc.perform(MockMvcRequestBuilders.get("/api/equipment/vests/soldier/" + testSoldier.getId()))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$", Matchers.hasSize(1)))
                .andExpect(MockMvcResultMatchers.jsonPath("$[0].vestType").value("Body Armor"))
                .andExpect(MockMvcResultMatchers.jsonPath("$[0].protectionLevel").value("Level III"));
    }

    @Test
    public void testAddVest() throws Exception {
        String vestJson = String.format("""
                {
                  "soldier": {"id": %d},
                  "vestType": "Body Armor",
                  "protectionLevel": "Level II",
                  "color": "Black",
                  "size": "Medium"
                }
                """, testSoldier.getId());

        mockMvc.perform(MockMvcRequestBuilders.post("/api/equipment/vests")
                .contentType(MediaType.APPLICATION_JSON)
                .content(vestJson))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.vestType").value("Body Armor"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.protectionLevel").value("Level II"));
    }

    @Test
    public void testGetAllEquipmentForSoldier() throws Exception {
        Weapon weapon = new Weapon(testSoldier, "Rifle", "M4", 240, "5.56mm");
        Grenade grenade = new Grenade(testSoldier, "Fragmentation", "M67", 4, "4 second");
        Vest vest = new Vest(testSoldier, "Body Armor", "Level III", "Tan", "Large");
        MedicalKit kit = new MedicalKit(testSoldier, "First Aid Kit", "IFAK", 1);

        weaponRepository.save(weapon);
        grenadeRepository.save(grenade);
        vestRepository.save(vest);
        medicalKitRepository.save(kit);

        mockMvc.perform(MockMvcRequestBuilders.get("/api/equipment/soldier/" + testSoldier.getId()))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.weapons", Matchers.hasSize(1)))
                .andExpect(MockMvcResultMatchers.jsonPath("$.grenades", Matchers.hasSize(1)))
                .andExpect(MockMvcResultMatchers.jsonPath("$.vests", Matchers.hasSize(1)))
                .andExpect(MockMvcResultMatchers.jsonPath("$.medicalKits", Matchers.hasSize(1)));
    }

    @Test
    public void testGetMedicalKitsBySoldier() throws Exception {
        MedicalKit kit = new MedicalKit(testSoldier, "Medical Kit", "IFAK", 1);
        medicalKitRepository.save(kit);

        mockMvc.perform(MockMvcRequestBuilders.get("/api/equipment/medical-kits/soldier/" + testSoldier.getId()))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$", Matchers.hasSize(1)))
                .andExpect(MockMvcResultMatchers.jsonPath("$[0].kitType").value("Medical Kit"))
                .andExpect(MockMvcResultMatchers.jsonPath("$[0].kitName").value("IFAK"));
    }
}
