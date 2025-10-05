package com.society.management.repository;

import com.society.management.entity.Bill;
import com.society.management.entity.Bill.BillStatus;
import com.society.management.entity.Bill.BillType;
import com.society.management.entity.Apartment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface BillRepository extends JpaRepository<Bill, Long> {
    
    List<Bill> findByApartment(Apartment apartment);
    
    List<Bill> findByStatus(BillStatus status);
    
    List<Bill> findByType(BillType type);
    
    List<Bill> findByIsActiveTrue();
    
    @Query("SELECT b FROM Bill b WHERE b.apartment = :apartment AND b.status = :status AND b.isActive = true")
    List<Bill> findByApartmentAndStatus(@Param("apartment") Apartment apartment, @Param("status") BillStatus status);
    
    @Query("SELECT b FROM Bill b WHERE b.dueDate < :currentDate AND b.status = :status AND b.isActive = true")
    List<Bill> findOverdueBills(@Param("currentDate") LocalDateTime currentDate, @Param("status") BillStatus status);
    
    @Query("SELECT b FROM Bill b WHERE b.periodMonth = :month AND b.periodYear = :year AND b.isActive = true")
    List<Bill> findByPeriod(@Param("month") Integer month, @Param("year") Integer year);
    
    @Query("SELECT COUNT(b) FROM Bill b WHERE b.status = :status AND b.isActive = true")
    Long countBillsByStatus(@Param("status") BillStatus status);
    
    @Query("SELECT SUM(b.amount) FROM Bill b WHERE b.status = :status AND b.isActive = true")
    Double sumAmountByStatus(@Param("status") BillStatus status);
}
