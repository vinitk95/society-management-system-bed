package com.society.management.repository;

import com.society.management.entity.Booking;
import com.society.management.entity.Booking.BookingStatus;
import com.society.management.entity.Amenity;
import com.society.management.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    
    List<Booking> findByAmenity(Amenity amenity);
    
    List<Booking> findByUser(User user);
    
    List<Booking> findByStatus(BookingStatus status);
    
    List<Booking> findByIsActiveTrue();
    
    @Query("SELECT b FROM Booking b WHERE b.amenity = :amenity AND b.bookingDate = :bookingDate AND b.isActive = true")
    List<Booking> findByAmenityAndDate(@Param("amenity") Amenity amenity, @Param("bookingDate") LocalDateTime bookingDate);
    
    @Query("SELECT b FROM Booking b WHERE b.bookingDate >= :startDate AND b.bookingDate <= :endDate AND b.isActive = true")
    List<Booking> findByDateRange(@Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);
    
    @Query("SELECT b FROM Booking b WHERE b.bookingDate = :date AND b.isActive = true")
    List<Booking> findByDate(@Param("date") LocalDateTime date);
    
    @Query("SELECT COUNT(b) FROM Booking b WHERE b.amenity = :amenity AND b.bookingDate = :bookingDate AND b.status = :status AND b.isActive = true")
    Long countBookingsByAmenityAndDateAndStatus(@Param("amenity") Amenity amenity, @Param("bookingDate") LocalDateTime bookingDate, @Param("status") BookingStatus status);
}
