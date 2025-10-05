package com.society.management.controller;

import com.society.management.entity.Ticket;
import com.society.management.entity.Ticket.TicketPriority;
import com.society.management.entity.Ticket.TicketStatus;
import com.society.management.entity.Ticket.TicketType;
import com.society.management.service.TicketService;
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
@RequestMapping("/tickets")
public class TicketController {
    
    @Autowired
    private TicketService ticketService;
    
    // Get all tickets
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllTickets() {
        try {
            List<Ticket> tickets = ticketService.getAllTickets();
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", tickets);
            response.put("message", "Tickets retrieved successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Get ticket by ID
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getTicketById(@PathVariable Long id) {
        try {
            Optional<Ticket> ticket = ticketService.getTicketById(id);
            Map<String, Object> response = new HashMap<>();
            if (ticket.isPresent()) {
                response.put("success", true);
                response.put("data", ticket.get());
                response.put("message", "Ticket retrieved successfully");
                return ResponseEntity.ok(response);
            } else {
                response.put("success", false);
                response.put("error", "Ticket not found");
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Get tickets by apartment
    @GetMapping("/apartment/{apartmentId}")
    public ResponseEntity<Map<String, Object>> getTicketsByApartment(@PathVariable Long apartmentId) {
        try {
            List<Ticket> tickets = ticketService.getTicketsByApartment(apartmentId);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", tickets);
            response.put("message", "Tickets by apartment retrieved successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Get tickets by user
    @GetMapping("/user/{userId}")
    public ResponseEntity<Map<String, Object>> getTicketsByUser(@PathVariable Long userId) {
        try {
            List<Ticket> tickets = ticketService.getTicketsByUser(userId);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", tickets);
            response.put("message", "Tickets by user retrieved successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Get tickets by assigned to
    @GetMapping("/assigned/{assignedToId}")
    public ResponseEntity<Map<String, Object>> getTicketsByAssignedTo(@PathVariable Long assignedToId) {
        try {
            List<Ticket> tickets = ticketService.getTicketsByAssignedTo(assignedToId);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", tickets);
            response.put("message", "Tickets by assigned to retrieved successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Get tickets by status
    @GetMapping("/status/{status}")
    public ResponseEntity<Map<String, Object>> getTicketsByStatus(@PathVariable TicketStatus status) {
        try {
            List<Ticket> tickets = ticketService.getTicketsByStatus(status);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", tickets);
            response.put("message", "Tickets by status retrieved successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Get tickets by priority
    @GetMapping("/priority/{priority}")
    public ResponseEntity<Map<String, Object>> getTicketsByPriority(@PathVariable TicketPriority priority) {
        try {
            List<Ticket> tickets = ticketService.getTicketsByPriority(priority);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", tickets);
            response.put("message", "Tickets by priority retrieved successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Get tickets by type
    @GetMapping("/type/{type}")
    public ResponseEntity<Map<String, Object>> getTicketsByType(@PathVariable TicketType type) {
        try {
            List<Ticket> tickets = ticketService.getTicketsByType(type);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", tickets);
            response.put("message", "Tickets by type retrieved successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Get tickets by date range
    @GetMapping("/date-range")
    public ResponseEntity<Map<String, Object>> getTicketsByDateRange(@RequestParam String startDate, @RequestParam String endDate) {
        try {
            LocalDateTime startDateTime = LocalDateTime.parse(startDate);
            LocalDateTime endDateTime = LocalDateTime.parse(endDate);
            List<Ticket> tickets = ticketService.getTicketsByDateRange(startDateTime, endDateTime);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", tickets);
            response.put("message", "Tickets by date range retrieved successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Create ticket
    @PostMapping
    public ResponseEntity<Map<String, Object>> createTicket(@RequestParam Long apartmentId,
                                                          @RequestParam Long userId,
                                                          @RequestParam String title,
                                                          @RequestParam String description,
                                                          @RequestParam TicketType type,
                                                          @RequestParam(required = false) TicketPriority priority) {
        try {
            Ticket ticket = ticketService.createTicket(apartmentId, userId, title, description, type, priority);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", ticket);
            response.put("message", "Ticket created successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Update ticket
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateTicket(@PathVariable Long id,
                                                          @RequestParam(required = false) String title,
                                                          @RequestParam(required = false) String description,
                                                          @RequestParam(required = false) TicketType type,
                                                          @RequestParam(required = false) TicketPriority priority,
                                                          @RequestParam(required = false) TicketStatus status,
                                                          @RequestParam(required = false) Long assignedToId,
                                                          @RequestParam(required = false) String resolution) {
        try {
            Ticket ticket = ticketService.updateTicket(id, title, description, type, priority, status, assignedToId, resolution);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", ticket);
            response.put("message", "Ticket updated successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Update ticket status
    @PutMapping("/{id}/status")
    public ResponseEntity<Map<String, Object>> updateTicketStatus(@PathVariable Long id, @RequestParam TicketStatus status) {
        try {
            Ticket ticket = ticketService.updateTicketStatus(id, status);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", ticket);
            response.put("message", "Ticket status updated successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Assign ticket
    @PostMapping("/{id}/assign")
    public ResponseEntity<Map<String, Object>> assignTicket(@PathVariable Long id, @RequestParam Long assignedToId) {
        try {
            Ticket ticket = ticketService.assignTicket(id, assignedToId);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", ticket);
            response.put("message", "Ticket assigned successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Resolve ticket
    @PostMapping("/{id}/resolve")
    public ResponseEntity<Map<String, Object>> resolveTicket(@PathVariable Long id, @RequestParam String resolution) {
        try {
            Ticket ticket = ticketService.resolveTicket(id, resolution);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", ticket);
            response.put("message", "Ticket resolved successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Delete ticket
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteTicket(@PathVariable Long id) {
        try {
            ticketService.deleteTicket(id);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Ticket deleted successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
}
