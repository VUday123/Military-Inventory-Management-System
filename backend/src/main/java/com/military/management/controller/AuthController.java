package com.military.management.controller;

import com.military.management.service.RankedSoldierAccountService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final RankedSoldierAccountService rankedSoldierAccountService;

    public AuthController(AuthenticationManager authenticationManager, RankedSoldierAccountService rankedSoldierAccountService) {
        this.authenticationManager = authenticationManager;
        this.rankedSoldierAccountService = rankedSoldierAccountService;
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@RequestBody Map<String, String> body) {
        String username = body.getOrDefault("username", "");
        String password = body.getOrDefault("password", "");

        try {
            var authenticated = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(username, password));

            var accountOpt = rankedSoldierAccountService.getAccountByUsername(username);
            if (accountOpt.isEmpty()) {
                return ResponseEntity.status(404).build();
            }

            var account = accountOpt.get();
            var visible = rankedSoldierAccountService.getVisibleAccountsFor(account);
            var authorities = authenticated.getAuthorities().stream()
                    .map(authority -> authority.getAuthority())
                    .toList();

            return ResponseEntity.ok(Map.of(
                    "personnelId", account.getPersonnelId(),
                    "username", username,
                    "role", account.getRank(),
                    "authorities", authorities,
                    "accounts", visible
            ));
        } catch (AuthenticationException ex) {
            return ResponseEntity.status(401).build();
        }
    }
}
