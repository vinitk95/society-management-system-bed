package com.society.management.repository;

import com.society.management.entity.Ticket;
import com.society.management.entity.Ticket.TicketStatus;
import com.society.management.entity.Ticket.TicketPriority;
import com.society.management.entity.Ticket.TicketType;
import com.society.management.entity.Apartment;
import com.society.management.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, Long> {
    
    List<Ticket> findByApartment(Apartment apartment);
    
    List<Ticket> findByUser(User user);
    
    List<Ticket> findByAssignedTo(User assignedTo);
    
    List<Ticket> findByStatus(TicketStatus status);
    
    List<Ticket> findByPriority(TicketPriority priority);
    
    List<Ticket> findByType(TicketType type);
    
    List<Ticket> findByIsActiveTrue();
    
    @Query("SELECT t FROM Ticket t WHERE t.status = :status AND t.isActive = true")
    List<Ticket> findActiveTicketsByStatus(@Param("status") TicketStatus status);
    
    @Query("SELECT t FROM Ticket t WHERE t.priority = :priority AND t.isActive = true")
    List<Ticket> findActiveTicketsByPriority(@Param("priority") TicketPriority priority);
    
    @Query("SELECT t FROM Ticket t WHERE t.createdAt >= :startDate AND t.createdAt <= :endDate AND t.isActive = true")
    List<Ticket> findByDateRange(@Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);
    
    @Query("SELECT COUNT(t) FROM Ticket t WHERE t.status = :status AND t.isActive = true")
    Long countTicketsByStatus(@Param("status") TicketStatus status);
    
    @Query("SELECT COUNT(t) FROM Ticket t WHERE t.priority = :priority AND t.isActive = true")
    Long countTicketsByPriority(@Param("priority") TicketPriority priority);
}
