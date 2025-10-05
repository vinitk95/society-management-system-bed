package com.society.management.repository;

import com.society.management.entity.Payment;
import com.society.management.entity.Payment.PaymentStatus;
import com.society.management.entity.Payment.PaymentMethod;
import com.society.management.entity.Bill;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {
    
    List<Payment> findByBill(Bill bill);
    
    List<Payment> findByStatus(PaymentStatus status);
    
    List<Payment> findByMethod(PaymentMethod method);
    
    List<Payment> findByIsActiveTrue();
    
    @Query("SELECT p FROM Payment p WHERE p.paymentDate >= :startDate AND p.paymentDate <= :endDate AND p.isActive = true")
    List<Payment> findByDateRange(@Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);
    
    @Query("SELECT p FROM Payment p WHERE p.bill.apartment.id = :apartmentId AND p.isActive = true")
    List<Payment> findByApartmentId(@Param("apartmentId") Long apartmentId);
    
    @Query("SELECT COUNT(p) FROM Payment p WHERE p.status = :status AND p.isActive = true")
    Long countPaymentsByStatus(@Param("status") PaymentStatus status);
    
    @Query("SELECT SUM(p.amount) FROM Payment p WHERE p.status = :status AND p.isActive = true")
    Double sumAmountByStatus(@Param("status") PaymentStatus status);
}
