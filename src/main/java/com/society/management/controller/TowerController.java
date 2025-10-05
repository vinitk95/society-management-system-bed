package com.society.management.controller;

import com.society.management.entity.Tower;
import com.society.management.service.TowerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/towers")
public class TowerController {
    
    @Autowired
    private TowerService towerService;
    
    // Get all towers
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllTowers() {
        try {
            List<Tower> towers = towerService.getAllTowers();
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", towers);
            response.put("message", "Towers retrieved successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Get tower by ID
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getTowerById(@PathVariable Long id) {
        try {
            Optional<Tower> tower = towerService.getTowerById(id);
            Map<String, Object> response = new HashMap<>();
            if (tower.isPresent()) {
                response.put("success", true);
                response.put("data", tower.get());
                response.put("message", "Tower retrieved successfully");
                return ResponseEntity.ok(response);
            } else {
                response.put("success", false);
                response.put("error", "Tower not found");
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Get towers by name
    @GetMapping("/search")
    public ResponseEntity<Map<String, Object>> getTowersByName(@RequestParam String name) {
        try {
            List<Tower> towers = towerService.getTowersByName(name);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", towers);
            response.put("message", "Towers by name retrieved successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Create tower
    @PostMapping
    public ResponseEntity<Map<String, Object>> createTower(@RequestParam String name,
                                                          @RequestParam(required = false) String description,
                                                          @RequestParam(required = false) Integer totalFloors,
                                                          @RequestParam(required = false) Integer totalUnits) {
        try {
            Tower tower = towerService.createTower(name, description, totalFloors, totalUnits);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", tower);
            response.put("message", "Tower created successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Update tower
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateTower(@PathVariable Long id,
                                                          @RequestParam(required = false) String name,
                                                          @RequestParam(required = false) String description,
                                                          @RequestParam(required = false) Integer totalFloors,
                                                          @RequestParam(required = false) Integer totalUnits) {
        try {
            Tower tower = towerService.updateTower(id, name, description, totalFloors, totalUnits);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", tower);
            response.put("message", "Tower updated successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Delete tower
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteTower(@PathVariable Long id) {
        try {
            towerService.deleteTower(id);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Tower deleted successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
}
