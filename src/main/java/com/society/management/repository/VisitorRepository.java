package com.society.management.repository;

import com.society.management.entity.Visitor;
import com.society.management.entity.Visitor.VisitorStatus;
import com.society.management.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface VisitorRepository extends JpaRepository<Visitor, Long> {
    
    List<Visitor> findByUser(User user);
    
    List<Visitor> findByStatus(VisitorStatus status);
    
    List<Visitor> findByIsActiveTrue();
    
    @Query("SELECT v FROM Visitor v WHERE v.visitDate >= :startDate AND v.visitDate <= :endDate AND v.isActive = true")
    List<Visitor> findByDateRange(@Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);
    
    @Query("SELECT v FROM Visitor v WHERE v.visitDate = :date AND v.isActive = true")
    List<Visitor> findByDate(@Param("date") LocalDateTime date);
    
    @Query("SELECT v FROM Visitor v WHERE v.status = :status AND v.isActive = true")
    List<Visitor> findActiveVisitorsByStatus(@Param("status") VisitorStatus status);
    
    @Query("SELECT v FROM Visitor v WHERE v.checkInTime IS NOT NULL AND v.checkOutTime IS NULL AND v.isActive = true")
    List<Visitor> findCurrentlyCheckedInVisitors();
    
    @Query("SELECT COUNT(v) FROM Visitor v WHERE v.status = :status AND v.isActive = true")
    Long countVisitorsByStatus(@Param("status") VisitorStatus status);
    
    @Query("SELECT COUNT(v) FROM Visitor v WHERE v.visitDate = :date AND v.isActive = true")
    Long countVisitorsByDate(@Param("date") LocalDateTime date);
}
