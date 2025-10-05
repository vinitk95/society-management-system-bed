package com.society.management.controller;

import com.society.management.entity.Payment;
import com.society.management.entity.Payment.PaymentMethod;
import com.society.management.entity.Payment.PaymentStatus;
import com.society.management.service.PaymentService;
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
@RequestMapping("/payments")
public class PaymentController {
    
    @Autowired
    private PaymentService paymentService;
    
    // Get all payments
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllPayments() {
        try {
            List<Payment> payments = paymentService.getAllPayments();
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", payments);
            response.put("message", "Payments retrieved successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Get payment by ID
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getPaymentById(@PathVariable Long id) {
        try {
            Optional<Payment> payment = paymentService.getPaymentById(id);
            Map<String, Object> response = new HashMap<>();
            if (payment.isPresent()) {
                response.put("success", true);
                response.put("data", payment.get());
                response.put("message", "Payment retrieved successfully");
                return ResponseEntity.ok(response);
            } else {
                response.put("success", false);
                response.put("error", "Payment not found");
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Get payments by bill
    @GetMapping("/bill/{billId}")
    public ResponseEntity<Map<String, Object>> getPaymentsByBill(@PathVariable Long billId) {
        try {
            List<Payment> payments = paymentService.getPaymentsByBill(billId);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", payments);
            response.put("message", "Payments by bill retrieved successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Get payments by status
    @GetMapping("/status/{status}")
    public ResponseEntity<Map<String, Object>> getPaymentsByStatus(@PathVariable PaymentStatus status) {
        try {
            List<Payment> payments = paymentService.getPaymentsByStatus(status);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", payments);
            response.put("message", "Payments by status retrieved successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Get payments by method
    @GetMapping("/method/{method}")
    public ResponseEntity<Map<String, Object>> getPaymentsByMethod(@PathVariable PaymentMethod method) {
        try {
            List<Payment> payments = paymentService.getPaymentsByMethod(method);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", payments);
            response.put("message", "Payments by method retrieved successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Get payments by apartment
    @GetMapping("/apartment/{apartmentId}")
    public ResponseEntity<Map<String, Object>> getPaymentsByApartment(@PathVariable Long apartmentId) {
        try {
            List<Payment> payments = paymentService.getPaymentsByApartment(apartmentId);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", payments);
            response.put("message", "Payments by apartment retrieved successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Get payments by date range
    @GetMapping("/date-range")
    public ResponseEntity<Map<String, Object>> getPaymentsByDateRange(@RequestParam String startDate, @RequestParam String endDate) {
        try {
            LocalDateTime startDateTime = LocalDateTime.parse(startDate);
            LocalDateTime endDateTime = LocalDateTime.parse(endDate);
            List<Payment> payments = paymentService.getPaymentsByDateRange(startDateTime, endDateTime);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", payments);
            response.put("message", "Payments by date range retrieved successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Create payment
    @PostMapping
    public ResponseEntity<Map<String, Object>> createPayment(@RequestParam Long billId,
                                                           @RequestParam BigDecimal amount,
                                                           @RequestParam PaymentMethod method,
                                                           @RequestParam(required = false) String transactionId,
                                                           @RequestParam(required = false) String notes) {
        try {
            Payment payment = paymentService.createPayment(billId, amount, method, transactionId, notes);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", payment);
            response.put("message", "Payment created successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Update payment
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updatePayment(@PathVariable Long id,
                                                           @RequestParam(required = false) BigDecimal amount,
                                                           @RequestParam(required = false) PaymentMethod method,
                                                           @RequestParam(required = false) PaymentStatus status,
                                                           @RequestParam(required = false) String transactionId,
                                                           @RequestParam(required = false) String notes) {
        try {
            Payment payment = paymentService.updatePayment(id, amount, method, status, transactionId, notes);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", payment);
            response.put("message", "Payment updated successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Update payment status
    @PutMapping("/{id}/status")
    public ResponseEntity<Map<String, Object>> updatePaymentStatus(@PathVariable Long id, @RequestParam PaymentStatus status) {
        try {
            Payment payment = paymentService.updatePaymentStatus(id, status);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", payment);
            response.put("message", "Payment status updated successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Delete payment
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deletePayment(@PathVariable Long id) {
        try {
            paymentService.deletePayment(id);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Payment deleted successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Get total revenue
    @GetMapping("/revenue")
    public ResponseEntity<Map<String, Object>> getTotalRevenue() {
        try {
            BigDecimal revenue = paymentService.getTotalRevenue();
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", revenue);
            response.put("message", "Total revenue retrieved successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Get pending payments
    @GetMapping("/pending")
    public ResponseEntity<Map<String, Object>> getPendingPayments() {
        try {
            BigDecimal pending = paymentService.getPendingPayments();
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", pending);
            response.put("message", "Pending payments retrieved successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
}
