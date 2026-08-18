package com.military.management.service;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.military.management.repository.InMemoryRankedSoldierAccountRepository;
import org.junit.jupiter.api.Test;

class ChatbotServiceTest {

    private final ChatbotService chatbotService = new ChatbotService(new RankedSoldierAccountService(new InMemoryRankedSoldierAccountRepository()));

    @Test
    void superAdministratorCanRequestFullDatabaseSummary() {
        String answer = chatbotService.answer("super-admin", "Please give me all information in the database.");

        assertTrue(answer.contains("Database summary:"), "Super admin should receive a database summary response.");
        assertTrue(answer.contains("super-admin "), "Summary should include super-admin account details.");
        assertTrue(answer.contains("soldier"), "Summary should include lower-ranked soldier account details.");
    }

    @Test
    void nonAdminOnlyReceivesAccessibleAccountsInDatabaseSummary() {
        String answer = chatbotService.answer("soldier", "Show me everything in the database.");

        assertTrue(answer.contains("Database summary:"), "Soldier should receive a database summary response.");
        assertTrue(answer.contains("Only accounts you are authorized to view are shown."),
                "Non-admin summary should hide inaccessible accounts.");
        assertTrue(answer.contains("soldier"), "Summary should include the soldier's own account or visible accounts.");
    }
}
