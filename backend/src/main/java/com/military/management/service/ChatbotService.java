package com.military.management.service;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ChatbotService {

    private final RankedSoldierAccountService rankedSoldierAccountService;

    public ChatbotService(RankedSoldierAccountService rankedSoldierAccountService) {
        this.rankedSoldierAccountService = rankedSoldierAccountService;
    }

    public String answer(String username, String message) {
        if (message == null || message.isBlank()) {
            return "Please type a question, commander.";
        }

        RankedSoldierAccount viewer = rankedSoldierAccountService.getAccountByUsername(username)
                .orElse(null);
        if (viewer == null) {
            return "I cannot find your account. Please sign in again.";
        }

        String normalized = message.trim().toLowerCase();
        List<RankedSoldierAccount> visibleAccounts = rankedSoldierAccountService.getVisibleAccountsFor(viewer);
        String rank = viewer.getRank();
        String post = viewer.getPost();
        List<String> inventory = viewer.getInventory();

        if (normalized.contains("help") || normalized.contains("commands")) {
            return "Ask me about your rank, your inventory, or the visible soldiers you are authorized to view. For example: 'What is my rank?', 'Show my inventory', or 'Search soldier soldier-12'.";
        }

        if (isDatabaseRequest(normalized)) {
            return databaseSummary(viewer);
        }

        if (normalized.contains("who am i") || normalized.contains("my username")) {
            return String.format("You are signed in as %s with rank %s.", username, rank);
        }

        if (normalized.contains("my rank") || normalized.contains("rank")) {
            return String.format("Your current rank is %s.", rank);
        }

        if (normalized.contains("my post") || normalized.contains("post")) {
            return String.format("Your assigned post is %s.", post);
        }

        if (normalized.contains("inventory")) {
            if (inventory == null || inventory.isEmpty()) {
                return "No inventory items are assigned to your account yet.";
            }
            return String.format("Your inventory contains: %s.", String.join(", ", inventory));
        }

        if (normalized.contains("visible soldiers") || normalized.contains("soldiers i can see") || normalized.contains("can i see")) {
            int count = visibleAccounts.size();
            if (count == 0) {
                return "You currently do not have permission to view any soldier inventories.";
            }
            String indexSummary = visibleAccounts.stream()
                    .limit(6)
                    .map(account -> account.getUsername() + " (" + account.getRank() + ")")
                    .collect(Collectors.joining(", "));
            return String.format("You can view %d soldiers. First results: %s%s.", count, indexSummary, count > 6 ? " ..." : "");
        }

        if (normalized.startsWith("search soldier ") || normalized.startsWith("show soldier ") || normalized.startsWith("find soldier ")) {
            String lookup = normalized.replaceFirst("^(search|show|find) soldier ", "").trim();
            return answerForSoldier(lookup, visibleAccounts);
        }

        if (normalized.contains("dashboard")) {
            return "This dashboard shows your rank, inventory, and the soldiers you are authorized to view. Ask me for details about any of these items.";
        }

        return "I can help with questions about rank, inventory, visible soldiers, and your signed-in account. Try asking 'What is my rank?' or 'Show my inventory'.";
    }

    private boolean isDatabaseRequest(String normalized) {
        return normalized.contains("all information")
                || normalized.contains("all info")
                || normalized.contains("all data")
                || normalized.contains("whole database")
                || normalized.contains("everything in the database")
                || normalized.contains("database contents")
                || normalized.contains("database");
    }

    private String databaseSummary(RankedSoldierAccount viewer) {
        boolean isSuperAdmin = "SUPER ADMINISTRATOR".equalsIgnoreCase(viewer.getRank());
        List<RankedSoldierAccount> accounts = isSuperAdmin
                ? rankedSoldierAccountService.getAllAccounts()
                : rankedSoldierAccountService.getVisibleAccountsFor(viewer);

        if (accounts.isEmpty()) {
            return "I could not find any accessible account data in the database for your authorization level.";
        }

        String summary = String.format("Database summary: %d account(s) accessible. ", accounts.size());
        if (!isSuperAdmin) {
            summary += "Only accounts you are authorized to view are shown. ";
        }

        String detail = accounts.stream()
                .map(account -> String.format("%s (%s, %s): %s", account.getUsername(), account.getRank(), account.getPost(), String.join(", ", account.getInventory())))
                .collect(Collectors.joining("; "));
        return summary + detail;
    }

    private String answerForSoldier(String lookup, List<RankedSoldierAccount> visibleAccounts) {
        return visibleAccounts.stream()
                .filter(account -> account.getUsername().equalsIgnoreCase(lookup))
                .findFirst()
                .map(account -> String.format("Soldier %s is a %s assigned to %s. Inventory: %s.",
                        account.getUsername(),
                        account.getRank(),
                        account.getPost(),
                        String.join(", ", account.getInventory())))
                .orElse(String.format("No visible soldier was found with username '%s'.", lookup));
    }
}
