package com.society.management.service;

import com.society.management.dto.DashboardStatsDTO;
import com.society.management.entity.*;
import com.society.management.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Service
public class DashboardService {
    
    @Autowired
    private TowerRepository towerRepository;
    
    @Autowired
    private ApartmentRepository apartmentRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private BillRepository billRepository;
    
    @Autowired
    private PaymentRepository paymentRepository;
    
    @Autowired
    private TicketRepository ticketRepository;
    
    @Autowired
    private BookingRepository bookingRepository;
    
    public DashboardStatsDTO getDashboardStats() {
        DashboardStatsDTO stats = new DashboardStatsDTO();
        
        // Count towers
        stats.setTowers(towerRepository.countActiveTowers());
        
        // Count apartments
        stats.setApartments(apartmentRepository.countActiveApartments());
        
        // Count unsold apartments (vacant)
        stats.setUnsoldApartments(apartmentRepository.countApartmentsByStatus(Apartment.ApartmentStatus.VACANT));
        
        // Count owners and tenants
        stats.setOwners(userRepository.countActiveUsersByRole(ERole.ROLE_RESIDENT));
        stats.setTenants(userRepository.countActiveUsersByRole(ERole.ROLE_RESIDENT));
        
        // Count maintenance dues (overdue bills)
        stats.setMaintenanceDues(billRepository.countBillsByStatus(Bill.BillStatus.OVERDUE));
        
        // Calculate total revenue (paid payments)
        Double totalRevenue = paymentRepository.sumAmountByStatus(Payment.PaymentStatus.COMPLETED);
        stats.setTotalRevenue(totalRevenue != null ? BigDecimal.valueOf(totalRevenue) : BigDecimal.ZERO);
        
        // Calculate pending payments
        Double pendingPayments = billRepository.sumAmountByStatus(Bill.BillStatus.PENDING);
        stats.setPendingPayments(pendingPayments != null ? BigDecimal.valueOf(pendingPayments) : BigDecimal.ZERO);
        
        // Count open tickets
        stats.setOpenTickets(ticketRepository.countTicketsByStatus(Ticket.TicketStatus.OPEN));
        
        // Count today's bookings
        LocalDateTime today = LocalDateTime.now().with(LocalTime.MIN);
        LocalDateTime tomorrow = today.plusDays(1);
        List<Booking> todayBookings = bookingRepository.findByDateRange(today, tomorrow);
        stats.setTodayBookings((long) todayBookings.size());
        
        return stats;
    }
    
    public List<Booking> getTodaysBookings() {
        LocalDateTime today = LocalDateTime.now().with(LocalTime.MIN);
        LocalDateTime tomorrow = today.plusDays(1);
        return bookingRepository.findByDateRange(today, tomorrow);
    }
    
    public List<Bill> getPendingPayments() {
        return billRepository.findByStatus(Bill.BillStatus.PENDING);
    }
    
    public List<Ticket> getOpenTickets() {
        return ticketRepository.findActiveTicketsByStatus(Ticket.TicketStatus.OPEN);
    }
    
    public List<Bill> getUtilityBillsDue() {
        return billRepository.findByStatus(Bill.BillStatus.PENDING);
    }
}
