package com.military.management.controller;

import com.military.management.model.Weapon;
import com.military.management.model.Grenade;
import com.military.management.model.Vest;
import com.military.management.model.MedicalKit;
import com.military.management.repository.WeaponRepository;
import com.military.management.repository.GrenadeRepository;
import com.military.management.repository.VestRepository;
import com.military.management.repository.MedicalKitRepository;
import com.military.management.repository.SoldierRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@RestController
@RequestMapping("/api/equipment")
@CrossOrigin(origins = "*")
public class EquipmentController {

    @Autowired
    private WeaponRepository weaponRepository;

    @Autowired
    private GrenadeRepository grenadeRepository;

    @Autowired
    private VestRepository vestRepository;

    @Autowired
    private MedicalKitRepository medicalKitRepository;

    @Autowired
    private SoldierRepository soldierRepository;

    // Weapons Endpoints
    @GetMapping("/weapons/soldier/{soldierId}")
    public ResponseEntity<List<Weapon>> getWeaponsBySoldier(@PathVariable long soldierId) {
        return soldierRepository.findById(soldierId)
                .map(soldier -> ResponseEntity.ok(weaponRepository.findBySoldier(soldier)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/weapons")
    public ResponseEntity<Weapon> addWeapon(@RequestBody Weapon weapon) {
        if (weapon == null) {
            return ResponseEntity.badRequest().build();
        }
        Weapon saved = weaponRepository.save(weapon);
        return ResponseEntity.ok(Objects.requireNonNull(saved));
    }

    // Grenades Endpoints
    @GetMapping("/grenades/soldier/{soldierId}")
    public ResponseEntity<List<Grenade>> getGrenadesBySoldier(@PathVariable long soldierId) {
        return soldierRepository.findById(soldierId)
                .map(soldier -> ResponseEntity.ok(grenadeRepository.findBySoldier(soldier)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/grenades")
    public ResponseEntity<Grenade> addGrenade(@RequestBody Grenade grenade) {
        if (grenade == null) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(grenadeRepository.save(grenade));
    }

    // Vests Endpoints
    @GetMapping("/vests/soldier/{soldierId}")
    public ResponseEntity<List<Vest>> getVestsBySoldier(@PathVariable long soldierId) {
        return soldierRepository.findById(soldierId)
                .map(soldier -> ResponseEntity.ok(vestRepository.findBySoldier(soldier)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/vests")
    public ResponseEntity<Vest> addVest(@RequestBody Vest vest) {
        if (vest == null) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(vestRepository.save(vest));
    }

    // Medical kits endpoints
    @GetMapping("/medical-kits/soldier/{soldierId}")
    public ResponseEntity<List<MedicalKit>> getMedicalKitsBySoldier(@PathVariable long soldierId) {
        return soldierRepository.findById(soldierId)
                .map(soldier -> ResponseEntity.ok(medicalKitRepository.findBySoldier(soldier)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/medical-kits")
    public ResponseEntity<MedicalKit> addMedicalKit(@RequestBody MedicalKit medicalKit) {
        if (medicalKit == null) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(medicalKitRepository.save(medicalKit));
    }

    // Combined Equipment Endpoint
    @GetMapping("/soldier/{soldierId}")
    public ResponseEntity<Map<String, Object>> getAllEquipmentForSoldier(@PathVariable long soldierId) {
        return soldierRepository.findById(soldierId)
                .map(soldier -> {
                    Map<String, Object> equipment = new HashMap<>();
                    equipment.put("weapons", weaponRepository.findBySoldier(soldier));
                    equipment.put("grenades", grenadeRepository.findBySoldier(soldier));
                    equipment.put("vests", vestRepository.findBySoldier(soldier));
                    equipment.put("medicalKits", medicalKitRepository.findBySoldier(soldier));
                    equipment.put("soldier", soldier);
                    return ResponseEntity.ok(equipment);
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
