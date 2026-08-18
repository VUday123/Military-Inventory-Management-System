package com.military.management.controller;

import com.military.management.service.InventoryItem;
import com.military.management.service.MilitaryOperationsService;
import com.military.management.service.SoldierProfile;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/operations")
public class MilitaryOperationsController {

    private final MilitaryOperationsService militaryOperationsService;

    public MilitaryOperationsController(MilitaryOperationsService militaryOperationsService) {
        this.militaryOperationsService = militaryOperationsService;
    }

    @GetMapping("/dashboard")
    public Map<String, Long> dashboard() {
        return militaryOperationsService.getDashboardSummary();
    }

    @GetMapping("/soldiers")
    public List<SoldierProfile> soldiers() {
        return militaryOperationsService.getSoldiers();
    }

    @GetMapping("/inventory")
    public List<InventoryItem> inventory() {
        return militaryOperationsService.getInventory();
    }

    @GetMapping("/chat")
    public List<String> chat(@RequestParam String question) {
        return militaryOperationsService.chatResponse(question);
    }
}
