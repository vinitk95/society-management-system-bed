package com.society.management.service;

import com.society.management.dto.DashboardStatsDTO;
import com.society.management.entity.Apartment;
import com.society.management.entity.Bill;
import com.society.management.entity.Booking;
import com.society.management.entity.Ticket;
import com.society.management.repository.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class DashboardServiceTest {

    @Mock
    private TowerRepository towerRepository;

    @Mock
    private ApartmentRepository apartmentRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private BillRepository billRepository;

    @Mock
    private PaymentRepository paymentRepository;

    @Mock
    private TicketRepository ticketRepository;

    @Mock
    private BookingRepository bookingRepository;

    @InjectMocks
    private DashboardService dashboardService;

    @BeforeEach
    void setUp() {
        // Setup common mock behaviors
        when(towerRepository.countActiveTowers()).thenReturn(3L);
        when(apartmentRepository.countActiveApartments()).thenReturn(100L);
        when(apartmentRepository.countApartmentsByStatus(any())).thenReturn(5L);
        when(userRepository.countActiveUsersByRole(any())).thenReturn(80L);
        when(billRepository.countBillsByStatus(any())).thenReturn(15L);
        when(billRepository.sumAmountByStatus(any())).thenReturn(10000.0);
        when(paymentRepository.sumAmountByStatus(any())).thenReturn(50000.0);
        when(ticketRepository.countTicketsByStatus(any())).thenReturn(10L);
        when(bookingRepository.findByDateRange(any(), any())).thenReturn(Collections.emptyList());
    }

    @Test
    public void testGetDashboardStats() {
        // When
        DashboardStatsDTO result = dashboardService.getDashboardStats();

        // Then
        assertNotNull(result);
        assertEquals(3L, result.getTowers());
        assertEquals(100L, result.getApartments());
        assertEquals(5L, result.getUnsoldApartments());
        assertEquals(80L, result.getOwners());
        assertEquals(80L, result.getTenants());
        assertEquals(15L, result.getMaintenanceDues());
        assertEquals(BigDecimal.valueOf(50000), result.getTotalRevenue());
        assertEquals(BigDecimal.valueOf(10000), result.getPendingPayments());
        assertEquals(10L, result.getOpenTickets());
        assertEquals(0L, result.getTodayBookings());

        // Verify repository calls
        verify(towerRepository).countActiveTowers();
        verify(apartmentRepository).countActiveApartments();
        verify(apartmentRepository).countApartmentsByStatus(any());
        verify(userRepository, times(2)).countActiveUsersByRole(any());
        verify(billRepository).countBillsByStatus(any());
        verify(billRepository).sumAmountByStatus(any());
        verify(paymentRepository).sumAmountByStatus(any());
        verify(ticketRepository).countTicketsByStatus(any());
        verify(bookingRepository).findByDateRange(any(), any());
    }

    @Test
    public void testGetTodaysBookings() {
        // Given
        Booking booking1 = new Booking();
        Booking booking2 = new Booking();
        when(bookingRepository.findByDateRange(any(), any())).thenReturn(Arrays.asList(booking1, booking2));

        // When
        List<Booking> result = dashboardService.getTodaysBookings();

        // Then
        assertNotNull(result);
        assertEquals(2, result.size());
    }

    @Test
    public void testGetPendingPayments() {
        // Given
        Bill bill1 = new Bill();
        Bill bill2 = new Bill();
        when(billRepository.findByStatus(any())).thenReturn(Arrays.asList(bill1, bill2));

        // When
        List<Bill> result = dashboardService.getPendingPayments();

        // Then
        assertNotNull(result);
        assertEquals(2, result.size());
    }

    @Test
    public void testGetOpenTickets() {
        // Given
        Ticket ticket1 = new Ticket();
        Ticket ticket2 = new Ticket();
        when(ticketRepository.findActiveTicketsByStatus(any())).thenReturn(Arrays.asList(ticket1, ticket2));

        // When
        List<Ticket> result = dashboardService.getOpenTickets();

        // Then
        assertNotNull(result);
        assertEquals(2, result.size());
    }

    @Test
    public void testGetUtilityBillsDue() {
        // Given
        Bill bill1 = new Bill();
        Bill bill2 = new Bill();
        when(billRepository.findByStatus(any())).thenReturn(Arrays.asList(bill1, bill2));

        // When
        List<Bill> result = dashboardService.getUtilityBillsDue();

        // Then
        assertNotNull(result);
        assertEquals(2, result.size());
    }
}
