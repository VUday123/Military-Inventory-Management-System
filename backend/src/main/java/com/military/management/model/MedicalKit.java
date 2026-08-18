package com.military.management.model;

import jakarta.persistence.*;

@Entity
@Table(name = "medical_kits")
public class MedicalKit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "soldier_id", nullable = false)
    private Soldier soldier;

    private String kitType;
    private String kitName;
    private int quantity;
    private String condition;

    public MedicalKit() {}

    public MedicalKit(Soldier soldier, String kitType, String kitName, int quantity) {
        this.soldier = soldier;
        this.kitType = kitType;
        this.kitName = kitName;
        this.quantity = quantity;
        this.condition = "READY";
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Soldier getSoldier() { return soldier; }
    public void setSoldier(Soldier soldier) { this.soldier = soldier; }
    public String getKitType() { return kitType; }
    public void setKitType(String kitType) { this.kitType = kitType; }
    public String getKitName() { return kitName; }
    public void setKitName(String kitName) { this.kitName = kitName; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public String getCondition() { return condition; }
    public void setCondition(String condition) { this.condition = condition; }
}
