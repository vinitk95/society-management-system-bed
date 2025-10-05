package com.society.management.controller;

import com.society.management.entity.Bill;
import com.society.management.entity.Bill.BillStatus;
import com.society.management.entity.Bill.BillType;
import com.society.management.service.BillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/bills")
public class BillController {
    
    @Autowired
    private BillService billService;
    
    // Get all bills
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllBills() {
        try {
            List<Bill> bills = billService.getAllBills();
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", bills);
            response.put("message", "Bills retrieved successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Get bill by ID
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getBillById(@PathVariable Long id) {
        try {
            Optional<Bill> bill = billService.getBillById(id);
            Map<String, Object> response = new HashMap<>();
            if (bill.isPresent()) {
                response.put("success", true);
                response.put("data", bill.get());
                response.put("message", "Bill retrieved successfully");
                return ResponseEntity.ok(response);
            } else {
                response.put("success", false);
                response.put("error", "Bill not found");
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Get bills by apartment
    @GetMapping("/apartment/{apartmentId}")
    public ResponseEntity<Map<String, Object>> getBillsByApartment(@PathVariable Long apartmentId) {
        try {
            List<Bill> bills = billService.getBillsByApartment(apartmentId);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", bills);
            response.put("message", "Bills by apartment retrieved successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Get bills by status
    @GetMapping("/status/{status}")
    public ResponseEntity<Map<String, Object>> getBillsByStatus(@PathVariable BillStatus status) {
        try {
            List<Bill> bills = billService.getBillsByStatus(status);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", bills);
            response.put("message", "Bills by status retrieved successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Get bills by type
    @GetMapping("/type/{type}")
    public ResponseEntity<Map<String, Object>> getBillsByType(@PathVariable BillType type) {
        try {
            List<Bill> bills = billService.getBillsByType(type);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", bills);
            response.put("message", "Bills by type retrieved successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Get overdue bills
    @GetMapping("/overdue")
    public ResponseEntity<Map<String, Object>> getOverdueBills() {
        try {
            List<Bill> bills = billService.getOverdueBills();
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", bills);
            response.put("message", "Overdue bills retrieved successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Get bills by period
    @GetMapping("/period")
    public ResponseEntity<Map<String, Object>> getBillsByPeriod(@RequestParam Integer month, @RequestParam Integer year) {
        try {
            List<Bill> bills = billService.getBillsByPeriod(month, year);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", bills);
            response.put("message", "Bills by period retrieved successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Create bill
    @PostMapping
    public ResponseEntity<Map<String, Object>> createBill(@RequestParam Long apartmentId,
                                                         @RequestParam BillType type,
                                                         @RequestParam BigDecimal amount,
                                                         @RequestParam String dueDate,
                                                         @RequestParam String description,
                                                         @RequestParam(required = false) Integer periodMonth,
                                                         @RequestParam(required = false) Integer periodYear) {
        try {
            LocalDateTime dueDateTime = LocalDateTime.parse(dueDate);
            Bill bill = billService.createBill(apartmentId, type, amount, dueDateTime, description, periodMonth, periodYear);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", bill);
            response.put("message", "Bill created successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Update bill
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateBill(@PathVariable Long id,
                                                         @RequestParam(required = false) BillType type,
                                                         @RequestParam(required = false) BigDecimal amount,
                                                         @RequestParam(required = false) String dueDate,
                                                         @RequestParam(required = false) String description,
                                                         @RequestParam(required = false) BillStatus status,
                                                         @RequestParam(required = false) Integer periodMonth,
                                                         @RequestParam(required = false) Integer periodYear) {
        try {
            LocalDateTime dueDateTime = null;
            if (dueDate != null) {
                dueDateTime = LocalDateTime.parse(dueDate);
            }
            
            Bill bill = billService.updateBill(id, type, amount, dueDateTime, description, status, periodMonth, periodYear);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", bill);
            response.put("message", "Bill updated successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Update bill status
    @PutMapping("/{id}/status")
    public ResponseEntity<Map<String, Object>> updateBillStatus(@PathVariable Long id, @RequestParam BillStatus status) {
        try {
            Bill bill = billService.updateBillStatus(id, status);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", bill);
            response.put("message", "Bill status updated successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Delete bill
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteBill(@PathVariable Long id) {
        try {
            billService.deleteBill(id);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Bill deleted successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Generate monthly bills
    @PostMapping("/generate-monthly")
    public ResponseEntity<Map<String, Object>> generateMonthlyBills() {
        try {
            billService.generateMonthlyBills();
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Monthly bills generated successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
}
