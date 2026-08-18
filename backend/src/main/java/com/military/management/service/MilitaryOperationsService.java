package com.military.management.service;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class MilitaryOperationsService {

    private final List<SoldierProfile> soldiers = List.of(
            new SoldierProfile("S-001", "Aiden Brooks", "Captain", "Alpha Platoon", "Forward Base 7", "Active", MilitaryRole.COMMANDING_OFFICER, List.of("Service rifle", "Radio set")),
            new SoldierProfile("S-002", "Naomi Chen", "Lieutenant", "Alpha Platoon", "Forward Base 7", "Active", MilitaryRole.LOGISTICS_OFFICER, List.of("Cargo scanner", "Medical kit")),
            new SoldierProfile("S-003", "Daniel Ortiz", "Sergeant", "Bravo Platoon", "Camp Echo", "Deployed", MilitaryRole.WAREHOUSE_OFFICER, List.of("Warehouse key", "Portable scanner")),
            new SoldierProfile("S-004", "Lina Hassan", "Corporal", "Bravo Platoon", "Camp Echo", "Active", MilitaryRole.MAINTENANCE_OFFICER, List.of("Toolkit", "Drone battery")),
            new SoldierProfile("S-005", "Marcus Lee", "Private", "Charlie Platoon", "Rear Base 2", "Training", MilitaryRole.SOLDIER, List.of("Uniform set", "Water ration"))
    );

    private final List<InventoryItem> inventory = List.of(
            new InventoryItem("M4 Rifle", "Weapons", 24, 18, "Main Warehouse", "Operational", false),
            new InventoryItem("Ammunition Box", "Ammunition", 200, 145, "Main Warehouse", "Operational", false),
            new InventoryItem("Body Armor", "Protective Gear", 40, 27, "North Depot", "Needs Inspection", true),
            new InventoryItem("First Aid Kit", "Medical Supplies", 60, 52, "South Depot", "Operational", false),
            new InventoryItem("Radio Set", "Communication Equipment", 15, 10, "Main Warehouse", "Operational", false),
            new InventoryItem("Humvee", "Vehicles", 6, 4, "West Yard", "Maintenance Due", true)
    );

    public List<SoldierProfile> getSoldiers() {
        return soldiers;
    }

    public List<InventoryItem> getInventory() {
        return inventory;
    }

    public Map<String, Long> getDashboardSummary() {
        return Map.of(
                "totalSoldiers", (long) soldiers.size(),
                "activeDeployments", soldiers.stream().filter(this::isActiveOrDeployed).count(),
                "totalInventory", (long) inventory.size(),
                "lowStock", inventory.stream().filter(this::isLowStock).count(),
                "maintenanceDue", inventory.stream().filter(this::isMaintenanceDue).count()
        );
    }

    public List<InventoryItem> getLowStockItems() {
        return inventory.stream().filter(this::isLowStock).toList();
    }

    public List<InventoryItem> getMaintenanceDueItems() {
        return inventory.stream().filter(this::isMaintenanceDue).toList();
    }

    public List<String> chatResponse(String question) {
        String normalized = question == null ? "" : question.toLowerCase();
        if (normalized.contains("deployed")) {
            return soldiers.stream()
                    .filter(this::isDeployed)
                    .map(soldier -> soldier == null ? "" : soldier.getName())
                    .toList();
        }
        if (normalized.contains("low stock") || normalized.contains("low-stock")) {
            return getLowStockItems().stream().map(item -> item.getName() + " @ " + item.getWarehouse()).toList();
        }
        if (normalized.contains("maintenance")) {
            return getMaintenanceDueItems().stream()
                    .map(item -> item == null ? "" : item.getName())
                    .toList();
        }
        if (normalized.contains("inventory summary")) {
            return inventory.stream().map(item -> item.getName() + " - " + item.getAvailableStock() + " available").toList();
        }
        return List.of("I can help summarize deployments, low-stock items, maintenance due items, and inventory status.");
    }

    private boolean isActiveOrDeployed(SoldierProfile soldier) {
        return soldier != null && ("Active".equalsIgnoreCase(soldier.getStatus()) || "Deployed".equalsIgnoreCase(soldier.getStatus()));
    }

    private boolean isDeployed(SoldierProfile soldier) {
        return soldier != null && "Deployed".equalsIgnoreCase(soldier.getStatus());
    }

    private boolean isLowStock(InventoryItem item) {
        return item != null && item.getAvailableStock() < 15;
    }

    private boolean isMaintenanceDue(InventoryItem item) {
        return item != null && item.isMaintenanceDue();
    }
}
