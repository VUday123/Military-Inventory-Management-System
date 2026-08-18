package com.military.management.model;

import jakarta.persistence.*;

@Entity
@Table(name = "soldiers")
public class Soldier {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String soldierId;
    private String name;
    private String rank;
    private String unit;
    private String deploymentStatus;

    public Soldier() {}

    public Soldier(String soldierId, String name, String rank, String unit) {
        this.soldierId = soldierId;
        this.name = name;
        this.rank = rank;
        this.unit = unit;
        this.deploymentStatus = "ACTIVE";
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getSoldierId() { return soldierId; }
    public void setSoldierId(String soldierId) { this.soldierId = soldierId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getRank() { return rank; }
    public void setRank(String rank) { this.rank = rank; }
    public String getUnit() { return unit; }
    public void setUnit(String unit) { this.unit = unit; }
    public String getDeploymentStatus() { return deploymentStatus; }
    public void setDeploymentStatus(String deploymentStatus) { this.deploymentStatus = deploymentStatus; }
}
