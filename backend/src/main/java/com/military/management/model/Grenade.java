package com.military.management.model;

import jakarta.persistence.*;

@Entity
@Table(name = "grenades")
public class Grenade {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "soldier_id", nullable = false)
    private Soldier soldier;

    private String grenadeType;
    private String grenadeSubType;
    private int quantity;
    private String fuse;
    private String condition;

    public Grenade() {}

    public Grenade(Soldier soldier, String grenadeType, String grenadeSubType, int quantity, String fuse) {
        this.soldier = soldier;
        this.grenadeType = grenadeType;
        this.grenadeSubType = grenadeSubType;
        this.quantity = quantity;
        this.fuse = fuse;
        this.condition = "SAFE";
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Soldier getSoldier() { return soldier; }
    public void setSoldier(Soldier soldier) { this.soldier = soldier; }
    public String getGrenadeType() { return grenadeType; }
    public void setGrenadeType(String grenadeType) { this.grenadeType = grenadeType; }
    public String getGrenadeSubType() { return grenadeSubType; }
    public void setGrenadeSubType(String grenadeSubType) { this.grenadeSubType = grenadeSubType; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public String getFuse() { return fuse; }
    public void setFuse(String fuse) { this.fuse = fuse; }
    public String getCondition() { return condition; }
    public void setCondition(String condition) { this.condition = condition; }
}
