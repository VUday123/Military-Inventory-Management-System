package com.military.management.controller;

import com.military.management.model.MedicalKit;
import com.military.management.repository.MedicalKitRepository;
import com.military.management.repository.SoldierRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/medical-kits")
@CrossOrigin(origins = "*")
public class MedicalKitController {

    @Autowired
    private MedicalKitRepository medicalKitRepository;

    @Autowired
    private SoldierRepository soldierRepository;

    @GetMapping("/soldier/{soldierId}")
    public ResponseEntity<List<MedicalKit>> getMedicalKitsBySoldier(@PathVariable Long soldierId) {
        if (soldierId == null) {
            return ResponseEntity.badRequest().build();
        }
        return soldierRepository.findById(soldierId)
                .map(soldier -> ResponseEntity.ok(medicalKitRepository.findBySoldier(soldier)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<MedicalKit> addMedicalKit(@RequestBody MedicalKit medicalKit) {
        if (medicalKit == null) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(medicalKitRepository.save(medicalKit));
    }
}
