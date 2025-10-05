package com.society.management.controller;

import com.society.management.entity.Amenity;
import com.society.management.entity.Amenity.AmenityType;
import com.society.management.service.AmenityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/amenities")
public class AmenityController {
    
    @Autowired
    private AmenityService amenityService;
    
    // Get all amenities
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllAmenities() {
        try {
            List<Amenity> amenities = amenityService.getAllAmenities();
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", amenities);
            response.put("message", "Amenities retrieved successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Get amenity by ID
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getAmenityById(@PathVariable Long id) {
        try {
            Optional<Amenity> amenity = amenityService.getAmenityById(id);
            Map<String, Object> response = new HashMap<>();
            if (amenity.isPresent()) {
                response.put("success", true);
                response.put("data", amenity.get());
                response.put("message", "Amenity retrieved successfully");
                return ResponseEntity.ok(response);
            } else {
                response.put("success", false);
                response.put("error", "Amenity not found");
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Get amenities by type
    @GetMapping("/type/{type}")
    public ResponseEntity<Map<String, Object>> getAmenitiesByType(@PathVariable AmenityType type) {
        try {
            List<Amenity> amenities = amenityService.getAmenitiesByType(type);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", amenities);
            response.put("message", "Amenities by type retrieved successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Search amenities by name
    @GetMapping("/search")
    public ResponseEntity<Map<String, Object>> getAmenitiesByName(@RequestParam String name) {
        try {
            List<Amenity> amenities = amenityService.getAmenitiesByName(name);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", amenities);
            response.put("message", "Amenities by name retrieved successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Create amenity
    @PostMapping
    public ResponseEntity<Map<String, Object>> createAmenity(@RequestParam String name,
                                                           @RequestParam(required = false) String description,
                                                           @RequestParam AmenityType type,
                                                           @RequestParam(required = false) Integer maxCapacity,
                                                           @RequestParam(required = false) BigDecimal hourlyRate,
                                                           @RequestParam(required = false) Integer advanceBookingDays,
                                                           @RequestParam(required = false) Integer bookingDurationHours) {
        try {
            Amenity amenity = amenityService.createAmenity(name, description, type, maxCapacity, hourlyRate, advanceBookingDays, bookingDurationHours);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", amenity);
            response.put("message", "Amenity created successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Update amenity
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateAmenity(@PathVariable Long id,
                                                           @RequestParam(required = false) String name,
                                                           @RequestParam(required = false) String description,
                                                           @RequestParam(required = false) AmenityType type,
                                                           @RequestParam(required = false) Integer maxCapacity,
                                                           @RequestParam(required = false) BigDecimal hourlyRate,
                                                           @RequestParam(required = false) Integer advanceBookingDays,
                                                           @RequestParam(required = false) Integer bookingDurationHours) {
        try {
            Amenity amenity = amenityService.updateAmenity(id, name, description, type, maxCapacity, hourlyRate, advanceBookingDays, bookingDurationHours);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", amenity);
            response.put("message", "Amenity updated successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Delete amenity
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteAmenity(@PathVariable Long id) {
        try {
            amenityService.deleteAmenity(id);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Amenity deleted successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
}
