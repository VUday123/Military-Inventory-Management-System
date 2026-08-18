package com.military.management.controller;

import com.military.management.service.InventoryItem;
import com.military.management.service.MilitaryOperationsService;
import com.military.management.service.SoldierProfile;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.Map;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(MilitaryOperationsController.class)
@AutoConfigureMockMvc(addFilters = false)
class MilitaryOperationsControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private MilitaryOperationsService militaryOperationsService;

    @Test
    void dashboardReturnsSummary() throws Exception {
        when(militaryOperationsService.getDashboardSummary()).thenReturn(Map.of(
                "totalSoldiers", 5L,
                "activeDeployments", 3L,
                "totalInventory", 2L,
                "lowStock", 1L,
                "maintenanceDue", 1L
        ));

        mockMvc.perform(get("/api/operations/dashboard"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalSoldiers").value(5))
                .andExpect(jsonPath("$.lowStock").value(1));
    }

    @Test
    void soldiersReturnsProfiles() throws Exception {
        when(militaryOperationsService.getSoldiers()).thenReturn(List.of(
                new SoldierProfile("S-001", "Aiden Brooks", "Captain", "Alpha Platoon", "Forward Base 7", "Active", null, List.of("Rifle"))
        ));

        mockMvc.perform(get("/api/operations/soldiers"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$[0].name").value("Aiden Brooks"));
    }

    @Test
    void inventoryReturnsItems() throws Exception {
        when(militaryOperationsService.getInventory()).thenReturn(List.of(
                new InventoryItem("M4 Rifle", "Weapons", 24, 18, "Main Warehouse", "Operational", false)
        ));

        mockMvc.perform(get("/api/operations/inventory"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("M4 Rifle"));
    }

    @Test
    void chatReturnsResponseList() throws Exception {
        when(militaryOperationsService.chatResponse("deployed"))
                .thenReturn(List.of("Marcus Lee"));

        mockMvc.perform(get("/api/operations/chat").param("question", "deployed"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0]").value("Marcus Lee"));
    }
}
