package com.society.management.service;

import com.society.management.entity.Apartment;
import com.society.management.entity.Ticket;
import com.society.management.entity.Ticket.TicketPriority;
import com.society.management.entity.Ticket.TicketStatus;
import com.society.management.entity.Ticket.TicketType;
import com.society.management.entity.User;
import com.society.management.repository.ApartmentRepository;
import com.society.management.repository.TicketRepository;
import com.society.management.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class TicketService {
    
    @Autowired
    private TicketRepository ticketRepository;
    
    @Autowired
    private ApartmentRepository apartmentRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    public List<Ticket> getAllTickets() {
        return ticketRepository.findByIsActiveTrue();
    }
    
    public Optional<Ticket> getTicketById(Long id) {
        return ticketRepository.findById(id);
    }
    
    public List<Ticket> getTicketsByApartment(Long apartmentId) {
        Apartment apartment = apartmentRepository.findById(apartmentId)
                .orElseThrow(() -> new RuntimeException("Apartment not found with id: " + apartmentId));
        return ticketRepository.findByApartment(apartment);
    }
    
    public List<Ticket> getTicketsByUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));
        return ticketRepository.findByUser(user);
    }
    
    public List<Ticket> getTicketsByAssignedTo(Long assignedToId) {
        User assignedTo = userRepository.findById(assignedToId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + assignedToId));
        return ticketRepository.findByAssignedTo(assignedTo);
    }
    
    public List<Ticket> getTicketsByStatus(TicketStatus status) {
        return ticketRepository.findActiveTicketsByStatus(status);
    }
    
    public List<Ticket> getTicketsByPriority(TicketPriority priority) {
        return ticketRepository.findActiveTicketsByPriority(priority);
    }
    
    public List<Ticket> getTicketsByType(TicketType type) {
        return ticketRepository.findByType(type);
    }
    
    public List<Ticket> getTicketsByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        return ticketRepository.findByDateRange(startDate, endDate);
    }
    
    public Ticket createTicket(Long apartmentId, Long userId, String title, String description, 
                             TicketType type, TicketPriority priority) {
        Apartment apartment = apartmentRepository.findById(apartmentId)
                .orElseThrow(() -> new RuntimeException("Apartment not found with id: " + apartmentId));
        
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));
        
        Ticket ticket = new Ticket(apartment, user, title, description, type);
        ticket.setPriority(priority);
        ticket.setIsActive(true);
        
        return ticketRepository.save(ticket);
    }
    
    public Ticket updateTicket(Long id, String title, String description, TicketType type, 
                             TicketPriority priority, TicketStatus status, Long assignedToId, String resolution) {
        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ticket not found with id: " + id));
        
        if (title != null) {
            ticket.setTitle(title);
        }
        
        if (description != null) {
            ticket.setDescription(description);
        }
        
        if (type != null) {
            ticket.setType(type);
        }
        
        if (priority != null) {
            ticket.setPriority(priority);
        }
        
        if (status != null) {
            ticket.setStatus(status);
        }
        
        if (assignedToId != null) {
            User assignedTo = userRepository.findById(assignedToId)
                    .orElseThrow(() -> new RuntimeException("User not found with id: " + assignedToId));
            ticket.setAssignedTo(assignedTo);
        }
        
        if (resolution != null) {
            ticket.setResolution(resolution);
        }
        
        // If status is resolved, set resolved date
        if (status == TicketStatus.RESOLVED || status == TicketStatus.CLOSED) {
            ticket.setResolvedAt(LocalDateTime.now());
        }
        
        return ticketRepository.save(ticket);
    }
    
    public Ticket updateTicketStatus(Long id, TicketStatus status) {
        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ticket not found with id: " + id));
        
        ticket.setStatus(status);
        
        // If status is resolved, set resolved date
        if (status == TicketStatus.RESOLVED || status == TicketStatus.CLOSED) {
            ticket.setResolvedAt(LocalDateTime.now());
        }
        
        return ticketRepository.save(ticket);
    }
    
    public Ticket assignTicket(Long id, Long assignedToId) {
        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ticket not found with id: " + id));
        
        User assignedTo = userRepository.findById(assignedToId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + assignedToId));
        
        ticket.setAssignedTo(assignedTo);
        ticket.setStatus(TicketStatus.IN_PROGRESS);
        
        return ticketRepository.save(ticket);
    }
    
    public Ticket resolveTicket(Long id, String resolution) {
        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ticket not found with id: " + id));
        
        ticket.setResolution(resolution);
        ticket.setStatus(TicketStatus.RESOLVED);
        ticket.setResolvedAt(LocalDateTime.now());
        
        return ticketRepository.save(ticket);
    }
    
    public void deleteTicket(Long id) {
        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ticket not found with id: " + id));
        
        ticket.setIsActive(false);
        ticketRepository.save(ticket);
    }
}
