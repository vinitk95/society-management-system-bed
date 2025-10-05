package com.society.management.controller;

import com.society.management.entity.Booking;
import com.society.management.entity.Booking.BookingStatus;
import com.society.management.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/bookings")
public class BookingController {
    
    @Autowired
    private BookingService bookingService;
    
    // Get all bookings
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllBookings() {
        try {
            List<Booking> bookings = bookingService.getAllBookings();
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", bookings);
            response.put("message", "Bookings retrieved successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Get booking by ID
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getBookingById(@PathVariable Long id) {
        try {
            Optional<Booking> booking = bookingService.getBookingById(id);
            Map<String, Object> response = new HashMap<>();
            if (booking.isPresent()) {
                response.put("success", true);
                response.put("data", booking.get());
                response.put("message", "Booking retrieved successfully");
                return ResponseEntity.ok(response);
            } else {
                response.put("success", false);
                response.put("error", "Booking not found");
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Get bookings by user
    @GetMapping("/user/{userId}")
    public ResponseEntity<Map<String, Object>> getBookingsByUser(@PathVariable Long userId) {
        try {
            List<Booking> bookings = bookingService.getBookingsByUser(userId);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", bookings);
            response.put("message", "User bookings retrieved successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Get bookings by amenity
    @GetMapping("/amenity/{amenityId}")
    public ResponseEntity<Map<String, Object>> getBookingsByAmenity(@PathVariable Long amenityId) {
        try {
            List<Booking> bookings = bookingService.getBookingsByAmenity(amenityId);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", bookings);
            response.put("message", "Amenity bookings retrieved successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Get bookings by status
    @GetMapping("/status/{status}")
    public ResponseEntity<Map<String, Object>> getBookingsByStatus(@PathVariable BookingStatus status) {
        try {
            List<Booking> bookings = bookingService.getBookingsByStatus(status);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", bookings);
            response.put("message", "Bookings by status retrieved successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Get today's bookings
    @GetMapping("/today")
    public ResponseEntity<Map<String, Object>> getTodaysBookings() {
        try {
            List<Booking> bookings = bookingService.getTodaysBookings();
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", bookings);
            response.put("message", "Today's bookings retrieved successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Create booking
    @PostMapping
    public ResponseEntity<Map<String, Object>> createBooking(@RequestParam Long amenityId,
                                                           @RequestParam Long userId,
                                                           @RequestParam String bookingDate,
                                                           @RequestParam String startTime,
                                                           @RequestParam String endTime,
                                                           @RequestParam(required = false) String notes) {
        try {
            LocalDateTime bookingDateTime = LocalDateTime.parse(bookingDate);
            LocalTime startTimeObj = LocalTime.parse(startTime);
            LocalTime endTimeObj = LocalTime.parse(endTime);
            
            Booking booking = bookingService.createBooking(amenityId, userId, bookingDateTime, startTimeObj, endTimeObj, notes);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", booking);
            response.put("message", "Booking created successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Update booking
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateBooking(@PathVariable Long id,
                                                           @RequestParam(required = false) String bookingDate,
                                                           @RequestParam(required = false) String startTime,
                                                           @RequestParam(required = false) String endTime,
                                                           @RequestParam(required = false) String notes) {
        try {
            LocalDateTime bookingDateTime = null;
            LocalTime startTimeObj = null;
            LocalTime endTimeObj = null;
            
            if (bookingDate != null) {
                bookingDateTime = LocalDateTime.parse(bookingDate);
            }
            if (startTime != null) {
                startTimeObj = LocalTime.parse(startTime);
            }
            if (endTime != null) {
                endTimeObj = LocalTime.parse(endTime);
            }
            
            Booking booking = bookingService.updateBooking(id, bookingDateTime, startTimeObj, endTimeObj, notes);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", booking);
            response.put("message", "Booking updated successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Update booking status
    @PutMapping("/{id}/status")
    public ResponseEntity<Map<String, Object>> updateBookingStatus(@PathVariable Long id, @RequestParam BookingStatus status) {
        try {
            Booking booking = bookingService.updateBookingStatus(id, status);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", booking);
            response.put("message", "Booking status updated successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Delete booking
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteBooking(@PathVariable Long id) {
        try {
            bookingService.deleteBooking(id);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Booking deleted successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
}
