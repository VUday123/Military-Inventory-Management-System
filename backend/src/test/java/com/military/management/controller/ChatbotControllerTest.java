package com.military.management.controller;

import com.military.management.service.ChatbotService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

class ChatbotControllerTest {

    @Test
    void chatReturnsAnswerForAuthenticatedUser() {
        ChatbotService chatbotService = Mockito.mock(ChatbotService.class);
        ChatbotController controller = new ChatbotController(chatbotService);
        Authentication authentication = Mockito.mock(Authentication.class);

        when(authentication.getName()).thenReturn("super-admin");
        when(chatbotService.answer("super-admin", "show inventory")).thenReturn("Inventory summary response");

        var response = controller.chat(Map.of("question", "show inventory"), authentication);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).containsEntry("answer", "Inventory summary response");
    }
}
