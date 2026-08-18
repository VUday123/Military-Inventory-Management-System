package com.military.management.model;

import jakarta.persistence.*;

@Entity
@Table(name = "vests")
public class Vest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "soldier_id", nullable = false)
    private Soldier soldier;

    private String vestType;
    private String protectionLevel;
    private String color;
    private String size;
    private String condition;

    public Vest() {}

    public Vest(Soldier soldier, String vestType, String protectionLevel, String color, String size) {
        this.soldier = soldier;
        this.vestType = vestType;
        this.protectionLevel = protectionLevel;
        this.color = color;
        this.size = size;
        this.condition = "OPERATIONAL";
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Soldier getSoldier() { return soldier; }
    public void setSoldier(Soldier soldier) { this.soldier = soldier; }
    public String getVestType() { return vestType; }
    public void setVestType(String vestType) { this.vestType = vestType; }
    public String getProtectionLevel() { return protectionLevel; }
    public void setProtectionLevel(String protectionLevel) { this.protectionLevel = protectionLevel; }
    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }
    public String getSize() { return size; }
    public void setSize(String size) { this.size = size; }
    public String getCondition() { return condition; }
    public void setCondition(String condition) { this.condition = condition; }
}
