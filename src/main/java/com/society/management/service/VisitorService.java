package com.society.management.service;

import com.society.management.entity.User;
import com.society.management.entity.Visitor;
import com.society.management.entity.Visitor.VisitorStatus;
import com.society.management.repository.UserRepository;
import com.society.management.repository.VisitorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class VisitorService {
    
    @Autowired
    private VisitorRepository visitorRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    public List<Visitor> getAllVisitors() {
        return visitorRepository.findByIsActiveTrue();
    }
    
    public Optional<Visitor> getVisitorById(Long id) {
        return visitorRepository.findById(id);
    }
    
    public List<Visitor> getVisitorsByUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));
        return visitorRepository.findByUser(user);
    }
    
    public List<Visitor> getVisitorsByStatus(VisitorStatus status) {
        return visitorRepository.findActiveVisitorsByStatus(status);
    }
    
    public List<Visitor> getVisitorsByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        return visitorRepository.findByDateRange(startDate, endDate);
    }
    
    public List<Visitor> getVisitorsByDate(LocalDateTime date) {
        return visitorRepository.findByDate(date);
    }
    
    public List<Visitor> getCurrentlyCheckedInVisitors() {
        return visitorRepository.findCurrentlyCheckedInVisitors();
    }
    
    public Visitor createVisitor(Long userId, String visitorName, String visitorPhone, 
                               LocalDateTime visitDate, String purpose, String visitorAddress,
                               String idProofType, String idProofNumber) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));
        
        Visitor visitor = new Visitor(user, visitorName, visitorPhone, visitDate, purpose);
        visitor.setVisitorAddress(visitorAddress);
        visitor.setIdProofType(idProofType);
        visitor.setIdProofNumber(idProofNumber);
        visitor.setIsActive(true);
        
        return visitorRepository.save(visitor);
    }
    
    public Visitor updateVisitor(Long id, String visitorName, String visitorPhone, 
                               LocalDateTime visitDate, String purpose, String visitorAddress,
                               String idProofType, String idProofNumber, VisitorStatus status) {
        Visitor visitor = visitorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Visitor not found with id: " + id));
        
        if (visitorName != null) {
            visitor.setVisitorName(visitorName);
        }
        
        if (visitorPhone != null) {
            visitor.setVisitorPhone(visitorPhone);
        }
        
        if (visitDate != null) {
            visitor.setVisitDate(visitDate);
        }
        
        if (purpose != null) {
            visitor.setPurpose(purpose);
        }
        
        if (visitorAddress != null) {
            visitor.setVisitorAddress(visitorAddress);
        }
        
        if (idProofType != null) {
            visitor.setIdProofType(idProofType);
        }
        
        if (idProofNumber != null) {
            visitor.setIdProofNumber(idProofNumber);
        }
        
        if (status != null) {
            visitor.setStatus(status);
        }
        
        return visitorRepository.save(visitor);
    }
    
    public Visitor checkInVisitor(Long id) {
        Visitor visitor = visitorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Visitor not found with id: " + id));
        
        visitor.setStatus(VisitorStatus.CHECKED_IN);
        visitor.setCheckInTime(LocalDateTime.now());
        
        return visitorRepository.save(visitor);
    }
    
    public Visitor checkOutVisitor(Long id) {
        Visitor visitor = visitorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Visitor not found with id: " + id));
        
        visitor.setStatus(VisitorStatus.CHECKED_OUT);
        visitor.setCheckOutTime(LocalDateTime.now());
        
        return visitorRepository.save(visitor);
    }
    
    public Visitor approveVisitor(Long id) {
        Visitor visitor = visitorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Visitor not found with id: " + id));
        
        visitor.setStatus(VisitorStatus.APPROVED);
        
        return visitorRepository.save(visitor);
    }
    
    public Visitor rejectVisitor(Long id) {
        Visitor visitor = visitorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Visitor not found with id: " + id));
        
        visitor.setStatus(VisitorStatus.REJECTED);
        
        return visitorRepository.save(visitor);
    }
    
    public void deleteVisitor(Long id) {
        Visitor visitor = visitorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Visitor not found with id: " + id));
        
        visitor.setIsActive(false);
        visitorRepository.save(visitor);
    }
}
