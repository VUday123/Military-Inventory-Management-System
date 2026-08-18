package com.military.management.controller;

import com.military.management.model.Soldier;
import com.military.management.repository.SoldierRepository;
import com.military.management.repository.WeaponRepository;
import com.military.management.repository.GrenadeRepository;
import com.military.management.repository.VestRepository;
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
public class SoldierControllerTest {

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

    @BeforeEach
    public void setUp() {
        weaponRepository.deleteAll();
        grenadeRepository.deleteAll();
        vestRepository.deleteAll();
        soldierRepository.deleteAll();
    }

    @Test
    public void testGetAllSoldiers() throws Exception {
        Soldier soldier = new Soldier("SOL001", "Test Soldier", "Captain", "Alpha Company");
        soldierRepository.save(soldier);

        mockMvc.perform(MockMvcRequestBuilders.get("/api/soldiers"))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$", Matchers.hasSize(1)))
                .andExpect(MockMvcResultMatchers.jsonPath("$[0].name").value("Test Soldier"))
                .andExpect(MockMvcResultMatchers.jsonPath("$[0].rank").value("Captain"));
    }

    @Test
    public void testCreateSoldier() throws Exception {
        String soldierJson = """
                {
                  "soldierId": "SOL002",
                  "name": "New Soldier",
                  "rank": "Sergeant",
                  "unit": "Bravo Company",
                  "deploymentStatus": "ACTIVE"
                }
                """;

        mockMvc.perform(MockMvcRequestBuilders.post("/api/soldiers")
                .contentType(MediaType.APPLICATION_JSON)
                .content(soldierJson))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.name").value("New Soldier"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.rank").value("Sergeant"));
    }

    @Test
    public void testGetSoldierById() throws Exception {
        Soldier soldier = new Soldier("SOL003", "Named Soldier", "Private", "Charlie Company");
        Soldier saved = soldierRepository.save(soldier);

        mockMvc.perform(MockMvcRequestBuilders.get("/api/soldiers/" + saved.getId()))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.name").value("Named Soldier"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.rank").value("Private"));
    }

    @Test
    public void testGetSoldierByIdNotFound() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get("/api/soldiers/999"))
                .andExpect(MockMvcResultMatchers.status().isNotFound());
    }
}
