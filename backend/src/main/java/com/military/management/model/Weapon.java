package com.military.management.model;

import jakarta.persistence.*;

@Entity
@Table(name = "weapons")
public class Weapon {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "soldier_id", nullable = false)
    private Soldier soldier;

    private String gunType;
    private String gunModel;
    private int bulletCount;
    private String caliber;
    private String condition;

    public Weapon() {}

    public Weapon(Soldier soldier, String gunType, String gunModel, int bulletCount, String caliber) {
        this.soldier = soldier;
        this.gunType = gunType;
        this.gunModel = gunModel;
        this.bulletCount = bulletCount;
        this.caliber = caliber;
        this.condition = "OPERATIONAL";
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Soldier getSoldier() { return soldier; }
    public void setSoldier(Soldier soldier) { this.soldier = soldier; }
    public String getGunType() { return gunType; }
    public void setGunType(String gunType) { this.gunType = gunType; }
    public String getGunModel() { return gunModel; }
    public void setGunModel(String gunModel) { this.gunModel = gunModel; }
    public int getBulletCount() { return bulletCount; }
    public void setBulletCount(int bulletCount) { this.bulletCount = bulletCount; }
    public String getCalliber() { return caliber; }
    public void setCalliber(String caliber) { this.caliber = caliber; }
    public String getCondition() { return condition; }
    public void setCondition(String condition) { this.condition = condition; }
}
