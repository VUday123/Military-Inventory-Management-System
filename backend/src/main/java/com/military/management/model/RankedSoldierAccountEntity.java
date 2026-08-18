package com.military.management.model;

import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "ranked_soldier_accounts")
public class RankedSoldierAccountEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "personnel_id", nullable = false, unique = true)
    private String personnelId;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false)
    private String rank;

    @Column(nullable = false)
    private String post;

    @Column(nullable = false)
    private String password;

    @ElementCollection
    private List<String> inventory = new ArrayList<>();

    public RankedSoldierAccountEntity() {
    }

    public RankedSoldierAccountEntity(String username, String rank, String post, String password, List<String> inventory) {
        this.personnelId = buildPersonnelId(username);
        this.username = username;
        this.rank = rank;
        this.post = post;
        this.password = password;
        this.inventory = new ArrayList<>(inventory);
    }

    public RankedSoldierAccountEntity(String personnelId, String username, String rank, String post, String password, List<String> inventory) {
        this.personnelId = personnelId;
        this.username = username;
        this.rank = rank;
        this.post = post;
        this.password = password;
        this.inventory = new ArrayList<>(inventory);
    }

    private static String buildPersonnelId(String username) {
        return "PERS-" + (username == null ? "UNKNOWN" : username.toUpperCase().replaceAll("[^A-Z0-9]+", "-"));
    }

    public Long getId() {
        return id;
    }

    public String getPersonnelId() {
        return personnelId;
    }

    public void setPersonnelId(String personnelId) {
        this.personnelId = personnelId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getRank() {
        return rank;
    }

    public void setRank(String rank) {
        this.rank = rank;
    }

    public String getPost() {
        return post;
    }

    public void setPost(String post) {
        this.post = post;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public List<String> getInventory() {
        return inventory;
    }

    public void setInventory(List<String> inventory) {
        this.inventory = new ArrayList<>(inventory);
    }
}
