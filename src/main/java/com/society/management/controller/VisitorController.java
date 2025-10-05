package com.society.management.controller;

import com.society.management.entity.Visitor;
import com.society.management.entity.Visitor.VisitorStatus;
import com.society.management.service.VisitorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/visitors")
public class VisitorController {
    
    @Autowired
    private VisitorService visitorService;
    
    // Get all visitors
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllVisitors() {
        try {
            List<Visitor> visitors = visitorService.getAllVisitors();
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", visitors);
            response.put("message", "Visitors retrieved successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Get visitor by ID
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getVisitorById(@PathVariable Long id) {
        try {
            Optional<Visitor> visitor = visitorService.getVisitorById(id);
            Map<String, Object> response = new HashMap<>();
            if (visitor.isPresent()) {
                response.put("success", true);
                response.put("data", visitor.get());
                response.put("message", "Visitor retrieved successfully");
                return ResponseEntity.ok(response);
            } else {
                response.put("success", false);
                response.put("error", "Visitor not found");
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Get visitors by user
    @GetMapping("/user/{userId}")
    public ResponseEntity<Map<String, Object>> getVisitorsByUser(@PathVariable Long userId) {
        try {
            List<Visitor> visitors = visitorService.getVisitorsByUser(userId);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", visitors);
            response.put("message", "Visitors by user retrieved successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Get visitors by status
    @GetMapping("/status/{status}")
    public ResponseEntity<Map<String, Object>> getVisitorsByStatus(@PathVariable VisitorStatus status) {
        try {
            List<Visitor> visitors = visitorService.getVisitorsByStatus(status);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", visitors);
            response.put("message", "Visitors by status retrieved successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Get visitors by date
    @GetMapping("/date")
    public ResponseEntity<Map<String, Object>> getVisitorsByDate(@RequestParam String date) {
        try {
            LocalDateTime dateTime = LocalDateTime.parse(date);
            List<Visitor> visitors = visitorService.getVisitorsByDate(dateTime);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", visitors);
            response.put("message", "Visitors by date retrieved successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Get visitors by date range
    @GetMapping("/date-range")
    public ResponseEntity<Map<String, Object>> getVisitorsByDateRange(@RequestParam String startDate, @RequestParam String endDate) {
        try {
            LocalDateTime startDateTime = LocalDateTime.parse(startDate);
            LocalDateTime endDateTime = LocalDateTime.parse(endDate);
            List<Visitor> visitors = visitorService.getVisitorsByDateRange(startDateTime, endDateTime);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", visitors);
            response.put("message", "Visitors by date range retrieved successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Get currently checked in visitors
    @GetMapping("/checked-in")
    public ResponseEntity<Map<String, Object>> getCurrentlyCheckedInVisitors() {
        try {
            List<Visitor> visitors = visitorService.getCurrentlyCheckedInVisitors();
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", visitors);
            response.put("message", "Currently checked in visitors retrieved successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Create visitor
    @PostMapping
    public ResponseEntity<Map<String, Object>> createVisitor(@RequestParam Long userId,
                                                           @RequestParam String visitorName,
                                                           @RequestParam String visitorPhone,
                                                           @RequestParam String visitDate,
                                                           @RequestParam String purpose,
                                                           @RequestParam(required = false) String visitorAddress,
                                                           @RequestParam(required = false) String idProofType,
                                                           @RequestParam(required = false) String idProofNumber) {
        try {
            LocalDateTime visitDateTime = LocalDateTime.parse(visitDate);
            Visitor visitor = visitorService.createVisitor(userId, visitorName, visitorPhone, visitDateTime, purpose, visitorAddress, idProofType, idProofNumber);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", visitor);
            response.put("message", "Visitor created successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Update visitor
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateVisitor(@PathVariable Long id,
                                                           @RequestParam(required = false) String visitorName,
                                                           @RequestParam(required = false) String visitorPhone,
                                                           @RequestParam(required = false) String visitDate,
                                                           @RequestParam(required = false) String purpose,
                                                           @RequestParam(required = false) String visitorAddress,
                                                           @RequestParam(required = false) String idProofType,
                                                           @RequestParam(required = false) String idProofNumber,
                                                           @RequestParam(required = false) VisitorStatus status) {
        try {
            LocalDateTime visitDateTime = null;
            if (visitDate != null) {
                visitDateTime = LocalDateTime.parse(visitDate);
            }
            
            Visitor visitor = visitorService.updateVisitor(id, visitorName, visitorPhone, visitDateTime, purpose, visitorAddress, idProofType, idProofNumber, status);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", visitor);
            response.put("message", "Visitor updated successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Check in visitor
    @PostMapping("/{id}/check-in")
    public ResponseEntity<Map<String, Object>> checkInVisitor(@PathVariable Long id) {
        try {
            Visitor visitor = visitorService.checkInVisitor(id);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", visitor);
            response.put("message", "Visitor checked in successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Check out visitor
    @PostMapping("/{id}/check-out")
    public ResponseEntity<Map<String, Object>> checkOutVisitor(@PathVariable Long id) {
        try {
            Visitor visitor = visitorService.checkOutVisitor(id);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", visitor);
            response.put("message", "Visitor checked out successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Approve visitor
    @PostMapping("/{id}/approve")
    public ResponseEntity<Map<String, Object>> approveVisitor(@PathVariable Long id) {
        try {
            Visitor visitor = visitorService.approveVisitor(id);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", visitor);
            response.put("message", "Visitor approved successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Reject visitor
    @PostMapping("/{id}/reject")
    public ResponseEntity<Map<String, Object>> rejectVisitor(@PathVariable Long id) {
        try {
            Visitor visitor = visitorService.rejectVisitor(id);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", visitor);
            response.put("message", "Visitor rejected successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Delete visitor
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteVisitor(@PathVariable Long id) {
        try {
            visitorService.deleteVisitor(id);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Visitor deleted successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
}
