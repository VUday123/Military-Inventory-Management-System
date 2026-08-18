package com.military.management.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import com.military.management.repository.InMemoryRankedSoldierAccountRepository;
import org.junit.jupiter.api.Test;

class RankedSoldierAccountServiceTest {

    private final RankedSoldierAccountService service = new RankedSoldierAccountService(new InMemoryRankedSoldierAccountRepository());

    @Test
    void ensureRankedSoldierAccountsCreatesExpectedAccounts() {
        List<RankedSoldierAccount> accounts = service.ensureRankedSoldierAccounts();

        assertNotNull(accounts);
        assertFalse(accounts.isEmpty());
        assertEquals(150, accounts.size());
        assertEquals("SUPER ADMINISTRATOR", accounts.get(0).getRank());
        assertEquals("HQ Command Center", accounts.get(0).getPost());
    }

    @Test
    void seededAccountsIncludeInventoryAndAuthData() {
        List<RankedSoldierAccount> accounts = service.getAllAccounts();

        assertFalse(accounts.isEmpty());
        assertEquals(150, accounts.size());
        assertTrue(accounts.stream().allMatch(account -> !account.getInventory().isEmpty()));
        assertTrue(accounts.stream().allMatch(account -> account.getPassword() != null && !account.getPassword().isBlank()));
    }

    @Test
    void rankedSoldierAccountsFollowIncreasingDistributionByRank() {
        List<RankedSoldierAccount> accounts = service.ensureRankedSoldierAccounts();

        assertEquals(1, countByRank(accounts, "SUPER ADMINISTRATOR"));
        assertEquals(3, countByRank(accounts, "COMMANDING OFFICER"));
        assertEquals(7, countByRank(accounts, "LOGISTICS OFFICER"));
        assertEquals(15, countByRank(accounts, "WAREHOUSE OFFICER"));
        assertEquals(24, countByRank(accounts, "MAINTENANCE OFFICER"));
        assertEquals(40, countByRank(accounts, "UNIT OFFICER"));
        assertEquals(60, countByRank(accounts, "SOLDIER"));
    }

    private int countByRank(List<RankedSoldierAccount> accounts, String rank) {
        return (int) accounts.stream().filter(account -> rank.equals(account.getRank())).count();
    }

    @Test
    void seededAccountsContainRoleSpecificPostsAndInventory() {
        List<RankedSoldierAccount> accounts = service.ensureRankedSoldierAccounts();

        RankedSoldierAccount superAdministrator = accounts.stream()
                .filter(account -> "super-admin".equals(account.getUsername()))
                .findFirst()
                .orElseThrow();
        RankedSoldierAccount commandingOfficer = accounts.stream()
                .filter(account -> "commanding-officer".equals(account.getUsername()))
                .findFirst()
                .orElseThrow();
        RankedSoldierAccount logisticsOfficer = accounts.stream()
                .filter(account -> "logistics-officer".equals(account.getUsername()))
                .findFirst()
                .orElseThrow();

        assertEquals("HQ Command Center", superAdministrator.getPost());
        assertTrue(superAdministrator.getInventory().contains("Secure console"));
        assertEquals("Operations Command", commandingOfficer.getPost());
        assertTrue(commandingOfficer.getInventory().contains("Satellite beacon"));
        assertEquals("Supply Corridor", logisticsOfficer.getPost());
        assertTrue(logisticsOfficer.getInventory().contains("Supply manifest"));
    }

    @Test
    void higherRankCanViewLowerRankInventory() {
        RankedSoldierAccount superAdministrator = service.getAccountByUsername("super-admin").orElseThrow();
        RankedSoldierAccount soldier = service.getAccountByUsername("soldier").orElseThrow();

        assertTrue(service.canViewInventory(superAdministrator, soldier));
    }

    @Test
    void getVisibleAccountsForHigherRankIncludesLowerRankedSoldiers() {
        RankedSoldierAccount commandingOfficer = service.getAccountByUsername("commanding-officer").orElseThrow();
        List<RankedSoldierAccount> visibleAccounts = service.getVisibleAccountsFor(commandingOfficer);

        assertTrue(visibleAccounts.size() > 1, "Higher-ranked officers should see more than their own account");
        assertTrue(visibleAccounts.stream().anyMatch(account -> "soldier".equals(account.getUsername())));
    }

    @Test
    void lowerRankCannotViewHigherRankInventory() {
        RankedSoldierAccount soldier = service.getAccountByUsername("soldier").orElseThrow();
        RankedSoldierAccount superAdministrator = service.getAccountByUsername("super-admin").orElseThrow();

        assertFalse(service.canViewInventory(soldier, superAdministrator));
    }
}
