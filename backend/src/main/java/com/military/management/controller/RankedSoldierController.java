package com.military.management.controller;

import com.military.management.service.RankedSoldierAccount;
import com.military.management.service.RankedSoldierAccountService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/ranked-soldiers")
public class RankedSoldierController {

    private final RankedSoldierAccountService rankedSoldierAccountService;

    public RankedSoldierController(RankedSoldierAccountService rankedSoldierAccountService) {
        this.rankedSoldierAccountService = rankedSoldierAccountService;
    }

    @GetMapping
    public List<RankedSoldierAccount> getAllAccounts(Authentication authentication) {
        RankedSoldierAccount viewer = rankedSoldierAccountService.getAccountByUsername(authentication.getName())
                .orElseGet(() -> rankedSoldierAccountService.ensureRankedSoldierAccounts().stream()
                        .filter(account -> account.getUsername().equals(authentication.getName()))
                        .findFirst().orElseThrow());
        return rankedSoldierAccountService.getVisibleAccountsFor(viewer);
    }

    @GetMapping("/{username}")
    public ResponseEntity<RankedSoldierAccount> getAccount(@PathVariable String username, Authentication authentication) {
        RankedSoldierAccount viewer = rankedSoldierAccountService.getAccountByUsername(authentication.getName())
                .orElseGet(() -> rankedSoldierAccountService.ensureRankedSoldierAccounts().stream()
                        .filter(account -> account.getUsername().equals(authentication.getName()))
                        .findFirst().orElseThrow());
        RankedSoldierAccount target = rankedSoldierAccountService.getAccountByUsername(username).orElseThrow();
        if (!rankedSoldierAccountService.canViewInventory(viewer, target)) {
            return ResponseEntity.status(403).build();
        }
        return ResponseEntity.ok(target);
    }

    @GetMapping("/me")
    public ResponseEntity<RankedSoldierAccount> getMyAccount(Authentication authentication) {
        if (authentication == null || authentication.getName() == null) {
            return ResponseEntity.status(401).build();
        }
        var accountOpt = rankedSoldierAccountService.getAccountByUsername(authentication.getName());
        if (accountOpt.isEmpty()) {
            // Ensure accounts are seeded then try again
            rankedSoldierAccountService.ensureRankedSoldierAccounts();
            accountOpt = rankedSoldierAccountService.getAccountByUsername(authentication.getName());
        }
        return accountOpt.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.status(404).build());
    }

    @PutMapping("/{username}/inventory")
    public ResponseEntity<?> setInventory(@PathVariable String username, @RequestBody java.util.Map<String, java.util.List<String>> body, Authentication authentication) {
        RankedSoldierAccount viewer = rankedSoldierAccountService.getAccountByUsername(authentication.getName()).orElse(null);
        RankedSoldierAccount target = rankedSoldierAccountService.getAccountByUsername(username).orElse(null);
        if (viewer == null || target == null) return ResponseEntity.status(404).build();
        if (!rankedSoldierAccountService.canModifyInventory(viewer, target)) {
            return ResponseEntity.status(403).build();
        }
        var newInv = body.getOrDefault("inventory", java.util.List.of());
        boolean ok = rankedSoldierAccountService.updateInventory(username, newInv);
        return ok ? ResponseEntity.ok().build() : ResponseEntity.status(500).build();
    }

    @PostMapping("/{username}/inventory/add")
    public ResponseEntity<?> addInventoryItem(@PathVariable String username, @RequestBody java.util.Map<String, String> body, Authentication authentication) {
        RankedSoldierAccount viewer = rankedSoldierAccountService.getAccountByUsername(authentication.getName()).orElse(null);
        RankedSoldierAccount target = rankedSoldierAccountService.getAccountByUsername(username).orElse(null);
        if (viewer == null || target == null) return ResponseEntity.status(404).build();
        if (!rankedSoldierAccountService.canModifyInventory(viewer, target)) {
            return ResponseEntity.status(403).build();
        }
        String item = body.get("item");
        boolean ok = rankedSoldierAccountService.addInventoryItem(username, item);
        return ok ? ResponseEntity.ok().build() : ResponseEntity.badRequest().build();
    }

    @PostMapping("/{username}/inventory/remove")
    public ResponseEntity<?> removeInventoryItem(@PathVariable String username, @RequestBody java.util.Map<String, String> body, Authentication authentication) {
        RankedSoldierAccount viewer = rankedSoldierAccountService.getAccountByUsername(authentication.getName()).orElse(null);
        RankedSoldierAccount target = rankedSoldierAccountService.getAccountByUsername(username).orElse(null);
        if (viewer == null || target == null) return ResponseEntity.status(404).build();
        if (!rankedSoldierAccountService.canModifyInventory(viewer, target)) {
            return ResponseEntity.status(403).build();
        }
        String item = body.get("item");
        boolean ok = rankedSoldierAccountService.removeInventoryItem(username, item);
        return ok ? ResponseEntity.ok().build() : ResponseEntity.badRequest().build();
    }
}
