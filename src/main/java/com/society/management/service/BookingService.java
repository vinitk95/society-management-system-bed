package com.society.management.service;

import com.society.management.entity.Amenity;
import com.society.management.entity.Booking;
import com.society.management.entity.Booking.BookingStatus;
import com.society.management.entity.User;
import com.society.management.repository.AmenityRepository;
import com.society.management.repository.BookingRepository;
import com.society.management.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Service
public class BookingService {
    
    @Autowired
    private BookingRepository bookingRepository;
    
    @Autowired
    private AmenityRepository amenityRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    public List<Booking> getAllBookings() {
        return bookingRepository.findByIsActiveTrue();
    }
    
    public Optional<Booking> getBookingById(Long id) {
        return bookingRepository.findById(id);
    }
    
    public List<Booking> getBookingsByUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));
        return bookingRepository.findByUser(user);
    }
    
    public List<Booking> getBookingsByAmenity(Long amenityId) {
        Amenity amenity = amenityRepository.findById(amenityId)
                .orElseThrow(() -> new RuntimeException("Amenity not found with id: " + amenityId));
        return bookingRepository.findByAmenity(amenity);
    }
    
    public List<Booking> getBookingsByStatus(BookingStatus status) {
        return bookingRepository.findByStatus(status);
    }
    
    public List<Booking> getBookingsByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        return bookingRepository.findByDateRange(startDate, endDate);
    }
    
    public List<Booking> getTodaysBookings() {
        LocalDateTime today = LocalDateTime.now().with(LocalTime.MIN);
        LocalDateTime tomorrow = today.plusDays(1);
        return bookingRepository.findByDateRange(today, tomorrow);
    }
    
    public Booking createBooking(Long amenityId, Long userId, LocalDateTime bookingDate, 
                               LocalTime startTime, LocalTime endTime, String notes) {
        Amenity amenity = amenityRepository.findById(amenityId)
                .orElseThrow(() -> new RuntimeException("Amenity not found with id: " + amenityId));
        
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));
        
        // Check availability
        if (!isAmenityAvailable(amenity, bookingDate, startTime, endTime)) {
            throw new RuntimeException("Amenity is not available for the selected time slot");
        }
        
        // Calculate total amount
        BigDecimal totalAmount = calculateBookingAmount(amenity, startTime, endTime);
        
        Booking booking = new Booking(amenity, user, bookingDate, startTime, endTime, totalAmount);
        booking.setNotes(notes);
        booking.setIsActive(true);
        
        return bookingRepository.save(booking);
    }
    
    public Booking updateBooking(Long id, LocalDateTime bookingDate, LocalTime startTime, 
                               LocalTime endTime, String notes) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found with id: " + id));
        
        if (bookingDate != null) {
            booking.setBookingDate(bookingDate);
        }
        
        if (startTime != null) {
            booking.setStartTime(startTime);
        }
        
        if (endTime != null) {
            booking.setEndTime(endTime);
        }
        
        if (notes != null) {
            booking.setNotes(notes);
        }
        
        // Recalculate total amount if times changed
        if (startTime != null || endTime != null) {
            BigDecimal totalAmount = calculateBookingAmount(booking.getAmenity(), 
                    booking.getStartTime(), booking.getEndTime());
            booking.setTotalAmount(totalAmount);
        }
        
        return bookingRepository.save(booking);
    }
    
    public Booking updateBookingStatus(Long id, BookingStatus status) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found with id: " + id));
        
        booking.setStatus(status);
        return bookingRepository.save(booking);
    }
    
    public void deleteBooking(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found with id: " + id));
        
        booking.setIsActive(false);
        bookingRepository.save(booking);
    }
    
    public boolean isAmenityAvailable(Amenity amenity, LocalDateTime bookingDate, LocalTime startTime, LocalTime endTime) {
        List<Booking> existingBookings = bookingRepository.findByAmenityAndDate(amenity, bookingDate);
        
        for (Booking existingBooking : existingBookings) {
            if (existingBooking.getStatus() == BookingStatus.CONFIRMED || 
                existingBooking.getStatus() == BookingStatus.PENDING) {
                
                // Check for time overlap
                if (isTimeOverlap(startTime, endTime, existingBooking.getStartTime(), existingBooking.getEndTime())) {
                    return false;
                }
            }
        }
        
        return true;
    }
    
    private boolean isTimeOverlap(LocalTime start1, LocalTime end1, LocalTime start2, LocalTime end2) {
        return start1.isBefore(end2) && end1.isAfter(start2);
    }
    
    private BigDecimal calculateBookingAmount(Amenity amenity, LocalTime startTime, LocalTime endTime) {
        if (amenity.getHourlyRate() == null) {
            return BigDecimal.ZERO;
        }
        
        long hours = java.time.Duration.between(startTime, endTime).toHours();
        return amenity.getHourlyRate().multiply(BigDecimal.valueOf(hours));
    }
}
