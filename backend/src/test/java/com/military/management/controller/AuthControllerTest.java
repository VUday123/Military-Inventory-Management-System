package com.military.management.controller;

import com.military.management.service.RankedSoldierAccount;
import com.military.management.service.RankedSoldierAccountService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AuthController.class)
@AutoConfigureMockMvc(addFilters = false)
class AuthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AuthenticationManager authenticationManager;

    @MockBean
    private RankedSoldierAccountService rankedSoldierAccountService;

    @Test
    void loginReturnsVisibleAccountsWhenCredentialsAreValid() throws Exception {
                RankedSoldierAccount account = new RankedSoldierAccount("super-admin", "SUPER ADMINISTRATOR", "HQ", "secret", List.of("Key card"));

        when(authenticationManager.authenticate(any(UsernamePasswordAuthenticationToken.class)))
                .thenReturn(new UsernamePasswordAuthenticationToken("super-admin", "secret", List.of()));
        when(rankedSoldierAccountService.getAccountByUsername("super-admin")).thenReturn(Optional.of(account));
        when(rankedSoldierAccountService.getVisibleAccountsFor(account)).thenReturn(List.of(account));

        mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .content("""
                                {"username":"super-admin","password":"secret"}
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.personnelId").value("PERS-SUPER-ADMIN"))
                .andExpect(jsonPath("$.username").value("super-admin"))
                .andExpect(jsonPath("$.accounts[0].username").value("super-admin"));
    }

    @Test
    void loginReturnsUnauthorizedForInvalidCredentials() throws Exception {
        when(authenticationManager.authenticate(any(UsernamePasswordAuthenticationToken.class)))
                .thenThrow(new BadCredentialsException("bad credentials"));

        mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .content("""
                                {"username":"bad","password":"wrong"}
                                """))
                .andExpect(status().isUnauthorized());
    }
}
