package com.society.management.controller;

import com.society.management.entity.Apartment;
import com.society.management.entity.Apartment.ApartmentStatus;
import com.society.management.entity.Apartment.ApartmentType;
import com.society.management.service.ApartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/apartments")
public class ApartmentController {
    
    @Autowired
    private ApartmentService apartmentService;
    
    // Get all apartments
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllApartments() {
        try {
            List<Apartment> apartments = apartmentService.getAllApartments();
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", apartments);
            response.put("message", "Apartments retrieved successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Get apartment by ID
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getApartmentById(@PathVariable Long id) {
        try {
            Optional<Apartment> apartment = apartmentService.getApartmentById(id);
            Map<String, Object> response = new HashMap<>();
            if (apartment.isPresent()) {
                response.put("success", true);
                response.put("data", apartment.get());
                response.put("message", "Apartment retrieved successfully");
                return ResponseEntity.ok(response);
            } else {
                response.put("success", false);
                response.put("error", "Apartment not found");
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Get apartments by tower
    @GetMapping("/tower/{towerId}")
    public ResponseEntity<Map<String, Object>> getApartmentsByTower(@PathVariable Long towerId) {
        try {
            List<Apartment> apartments = apartmentService.getApartmentsByTower(towerId);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", apartments);
            response.put("message", "Apartments by tower retrieved successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Get apartments by status
    @GetMapping("/status/{status}")
    public ResponseEntity<Map<String, Object>> getApartmentsByStatus(@PathVariable ApartmentStatus status) {
        try {
            List<Apartment> apartments = apartmentService.getApartmentsByStatus(status);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", apartments);
            response.put("message", "Apartments by status retrieved successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Get apartments by type
    @GetMapping("/type/{type}")
    public ResponseEntity<Map<String, Object>> getApartmentsByType(@PathVariable ApartmentType type) {
        try {
            List<Apartment> apartments = apartmentService.getApartmentsByType(type);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", apartments);
            response.put("message", "Apartments by type retrieved successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Get apartments by owner
    @GetMapping("/owner/{ownerId}")
    public ResponseEntity<Map<String, Object>> getApartmentsByOwner(@PathVariable Long ownerId) {
        try {
            List<Apartment> apartments = apartmentService.getApartmentsByOwner(ownerId);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", apartments);
            response.put("message", "Apartments by owner retrieved successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Get apartments by tenant
    @GetMapping("/tenant/{tenantId}")
    public ResponseEntity<Map<String, Object>> getApartmentsByTenant(@PathVariable Long tenantId) {
        try {
            List<Apartment> apartments = apartmentService.getApartmentsByTenant(tenantId);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", apartments);
            response.put("message", "Apartments by tenant retrieved successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Create apartment
    @PostMapping
    public ResponseEntity<Map<String, Object>> createApartment(@RequestParam Long towerId,
                                                              @RequestParam Integer floorNumber,
                                                              @RequestParam String unit,
                                                              @RequestParam ApartmentType type,
                                                              @RequestParam BigDecimal areaSqft,
                                                              @RequestParam(required = false) BigDecimal monthlyRent,
                                                              @RequestParam(required = false) BigDecimal maintenanceFee) {
        try {
            Apartment apartment = apartmentService.createApartment(towerId, floorNumber, unit, type, areaSqft, monthlyRent, maintenanceFee);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", apartment);
            response.put("message", "Apartment created successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Update apartment
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateApartment(@PathVariable Long id,
                                                              @RequestParam(required = false) Long towerId,
                                                              @RequestParam(required = false) Integer floorNumber,
                                                              @RequestParam(required = false) String unit,
                                                              @RequestParam(required = false) ApartmentType type,
                                                              @RequestParam(required = false) BigDecimal areaSqft,
                                                              @RequestParam(required = false) ApartmentStatus status,
                                                              @RequestParam(required = false) Long ownerId,
                                                              @RequestParam(required = false) Long tenantId,
                                                              @RequestParam(required = false) BigDecimal monthlyRent,
                                                              @RequestParam(required = false) BigDecimal maintenanceFee) {
        try {
            Apartment apartment = apartmentService.updateApartment(id, towerId, floorNumber, unit, type, areaSqft, status, ownerId, tenantId, monthlyRent, maintenanceFee);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", apartment);
            response.put("message", "Apartment updated successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Delete apartment
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteApartment(@PathVariable Long id) {
        try {
            apartmentService.deleteApartment(id);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Apartment deleted successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Assign owner to apartment
    @PostMapping("/{id}/assign-owner")
    public ResponseEntity<Map<String, Object>> assignOwner(@PathVariable Long id, @RequestParam Long ownerId) {
        try {
            Apartment apartment = apartmentService.assignOwner(id, ownerId);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", apartment);
            response.put("message", "Owner assigned successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Assign tenant to apartment
    @PostMapping("/{id}/assign-tenant")
    public ResponseEntity<Map<String, Object>> assignTenant(@PathVariable Long id, @RequestParam Long tenantId) {
        try {
            Apartment apartment = apartmentService.assignTenant(id, tenantId);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", apartment);
            response.put("message", "Tenant assigned successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
}
