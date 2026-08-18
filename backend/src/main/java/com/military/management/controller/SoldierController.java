package com.military.management.controller;

import com.military.management.model.Soldier;
import com.military.management.repository.SoldierRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/soldiers")
@CrossOrigin(origins = "*")
public class SoldierController {

    @Autowired
    private SoldierRepository soldierRepository;

    @GetMapping
    public ResponseEntity<List<Soldier>> getAllSoldiers() {
        return ResponseEntity.ok(soldierRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Soldier> getSoldierById(@PathVariable Long id) {
        if (id == null) {
            return ResponseEntity.badRequest().build();
        }
        return soldierRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Soldier> createSoldier(@RequestBody Soldier soldier) {
        if (soldier == null) {
            return ResponseEntity.badRequest().build();
        }
        Soldier savedSoldier = soldierRepository.save(soldier);
        return ResponseEntity.ok(savedSoldier);
    }
}
