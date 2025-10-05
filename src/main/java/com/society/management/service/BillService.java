package com.society.management.service;

import com.society.management.entity.Apartment;
import com.society.management.entity.Bill;
import com.society.management.entity.Bill.BillStatus;
import com.society.management.entity.Bill.BillType;
import com.society.management.repository.ApartmentRepository;
import com.society.management.repository.BillRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class BillService {
    
    @Autowired
    private BillRepository billRepository;
    
    @Autowired
    private ApartmentRepository apartmentRepository;
    
    public List<Bill> getAllBills() {
        return billRepository.findByIsActiveTrue();
    }
    
    public Optional<Bill> getBillById(Long id) {
        return billRepository.findById(id);
    }
    
    public List<Bill> getBillsByApartment(Long apartmentId) {
        Apartment apartment = apartmentRepository.findById(apartmentId)
                .orElseThrow(() -> new RuntimeException("Apartment not found with id: " + apartmentId));
        return billRepository.findByApartment(apartment);
    }
    
    public List<Bill> getBillsByStatus(BillStatus status) {
        return billRepository.findByStatus(status);
    }
    
    public List<Bill> getBillsByType(BillType type) {
        return billRepository.findByType(type);
    }
    
    public List<Bill> getOverdueBills() {
        LocalDateTime now = LocalDateTime.now();
        return billRepository.findOverdueBills(now, BillStatus.PENDING);
    }
    
    public List<Bill> getBillsByPeriod(Integer month, Integer year) {
        return billRepository.findByPeriod(month, year);
    }
    
    public Bill createBill(Long apartmentId, BillType type, BigDecimal amount, 
                          LocalDateTime dueDate, String description, Integer periodMonth, Integer periodYear) {
        Apartment apartment = apartmentRepository.findById(apartmentId)
                .orElseThrow(() -> new RuntimeException("Apartment not found with id: " + apartmentId));
        
        Bill bill = new Bill(apartment, type, amount, dueDate, description);
        bill.setPeriodMonth(periodMonth);
        bill.setPeriodYear(periodYear);
        bill.setIsActive(true);
        
        return billRepository.save(bill);
    }
    
    public Bill updateBill(Long id, BillType type, BigDecimal amount, LocalDateTime dueDate, 
                          String description, BillStatus status, Integer periodMonth, Integer periodYear) {
        Bill bill = billRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bill not found with id: " + id));
        
        if (type != null) {
            bill.setType(type);
        }
        
        if (amount != null) {
            bill.setAmount(amount);
        }
        
        if (dueDate != null) {
            bill.setDueDate(dueDate);
        }
        
        if (description != null) {
            bill.setDescription(description);
        }
        
        if (status != null) {
            bill.setStatus(status);
        }
        
        if (periodMonth != null) {
            bill.setPeriodMonth(periodMonth);
        }
        
        if (periodYear != null) {
            bill.setPeriodYear(periodYear);
        }
        
        return billRepository.save(bill);
    }
    
    public Bill updateBillStatus(Long id, BillStatus status) {
        Bill bill = billRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bill not found with id: " + id));
        
        bill.setStatus(status);
        return billRepository.save(bill);
    }
    
    public void deleteBill(Long id) {
        Bill bill = billRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bill not found with id: " + id));
        
        bill.setIsActive(false);
        billRepository.save(bill);
    }
    
    public void generateMonthlyBills() {
        // This method would generate monthly bills for all apartments
        // Implementation would depend on business logic
        List<Apartment> apartments = apartmentRepository.findByIsActiveTrue();
        
        for (Apartment apartment : apartments) {
            if (apartment.getMonthlyRent() != null && apartment.getMonthlyRent().compareTo(BigDecimal.ZERO) > 0) {
                // Generate rent bill
                LocalDateTime dueDate = LocalDateTime.now().plusDays(30);
                createBill(apartment.getId(), BillType.RENT, apartment.getMonthlyRent(), 
                          dueDate, "Monthly rent for " + apartment.getTower().getName() + " - " + apartment.getUnit(),
                          LocalDateTime.now().getMonthValue(), LocalDateTime.now().getYear());
            }
            
            if (apartment.getMaintenanceFee() != null && apartment.getMaintenanceFee().compareTo(BigDecimal.ZERO) > 0) {
                // Generate maintenance bill
                LocalDateTime dueDate = LocalDateTime.now().plusDays(30);
                createBill(apartment.getId(), BillType.MAINTENANCE, apartment.getMaintenanceFee(), 
                          dueDate, "Monthly maintenance fee for " + apartment.getTower().getName() + " - " + apartment.getUnit(),
                          LocalDateTime.now().getMonthValue(), LocalDateTime.now().getYear());
            }
        }
    }
}
