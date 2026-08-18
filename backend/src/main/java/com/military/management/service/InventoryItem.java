package com.military.management.service;

public class InventoryItem {
    private final String name;
    private final String category;
    private final int quantity;
    private final int availableStock;
    private final String warehouse;
    private final String condition;
    private final boolean maintenanceDue;

    public InventoryItem(String name, String category, int quantity, int availableStock, String warehouse, String condition, boolean maintenanceDue) {
        this.name = name;
        this.category = category;
        this.quantity = quantity;
        this.availableStock = availableStock;
        this.warehouse = warehouse;
        this.condition = condition;
        this.maintenanceDue = maintenanceDue;
    }

    public String getName() { return name; }
    public String getCategory() { return category; }
    public int getQuantity() { return quantity; }
    public int getAvailableStock() { return availableStock; }
    public String getWarehouse() { return warehouse; }
    public String getCondition() { return condition; }
    public boolean isMaintenanceDue() { return maintenanceDue; }
}
