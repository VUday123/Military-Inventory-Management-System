package com.military.management.service;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Map;

import org.junit.jupiter.api.Test;

class MilitaryOperationsServiceTest {

    private final MilitaryOperationsService service = new MilitaryOperationsService();

    @Test
    void dashboardSummaryContainsCoreMetrics() {
        Map<String, Long> summary = service.getDashboardSummary();

        assertTrue(summary.containsKey("totalSoldiers"));
        assertTrue(summary.containsKey("activeDeployments"));
        assertTrue(summary.containsKey("totalInventory"));
        assertTrue(summary.containsKey("lowStock"));
        assertTrue(summary.containsKey("maintenanceDue"));
    }

    @Test
    void chatbotReturnsRelevantInventoryInsight() {
        assertFalse(service.chatResponse("show low stock items").isEmpty());
        assertFalse(service.chatResponse("what equipment requires maintenance").isEmpty());
    }
}
