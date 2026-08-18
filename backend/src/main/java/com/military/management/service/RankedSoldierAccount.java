package com.military.management.service;

import java.util.ArrayList;
import java.util.List;

public class RankedSoldierAccount {
    private final String personnelId;
    private final String username;
    private final String rank;
    private final String post;
    private final String password;
    private final List<String> inventory;

    public RankedSoldierAccount(String username, String rank, String post) {
        this(buildPersonnelId(username), username, rank, post, username + "123", List.of());
    }

    public RankedSoldierAccount(String username, String rank, String post, String password, List<String> inventory) {
        this(buildPersonnelId(username), username, rank, post, password, inventory);
    }

    public RankedSoldierAccount(String personnelId, String username, String rank, String post, String password, List<String> inventory) {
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

    public String getPersonnelId() {
        return personnelId;
    }

    public String getUsername() {
        return username;
    }

    public String getRank() {
        return rank;
    }

    public String getRole() {
        return rank;
    }

    public String getPost() {
        return post;
    }

    public String getPassword() {
        return password;
    }

    public List<String> getInventory() {
        return inventory;
    }
}
