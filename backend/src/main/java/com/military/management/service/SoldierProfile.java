package com.military.management.service;

import java.util.List;

public class SoldierProfile {
    private final String soldierId;
    private final String name;
    private final String rank;
    private final String platoon;
    private final String deploymentLocation;
    private final String status;
    private final MilitaryRole role;
    private final List<String> inventory;

    public SoldierProfile(String soldierId, String name, String rank, String platoon, String deploymentLocation, String status, MilitaryRole role, List<String> inventory) {
        this.soldierId = soldierId;
        this.name = name;
        this.rank = rank;
        this.platoon = platoon;
        this.deploymentLocation = deploymentLocation;
        this.status = status;
        this.role = role;
        this.inventory = List.copyOf(inventory);
    }

    public String getSoldierId() { return soldierId; }
    public String getName() { return name; }
    public String getRank() { return rank; }
    public String getPlatoon() { return platoon; }
    public String getDeploymentLocation() { return deploymentLocation; }
    public String getStatus() { return status; }
    public MilitaryRole getRole() { return role; }
    public List<String> getInventory() { return inventory; }
}
