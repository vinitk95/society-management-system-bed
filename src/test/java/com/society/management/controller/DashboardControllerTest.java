package com.society.management.controller;

import com.society.management.dto.DashboardStatsDTO;
import com.society.management.service.DashboardService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.ArrayList;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(DashboardController.class)
public class DashboardControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private DashboardService dashboardService;

    @Test
    public void testGetDashboardStats_Success() throws Exception {
        DashboardStatsDTO stats = new DashboardStatsDTO();
        stats.setTowers(3L);
        stats.setApartments(100L);
        stats.setUnsoldApartments(5L);
        stats.setOwners(80L);
        stats.setTenants(20L);
        stats.setMaintenanceDues(15L);
        stats.setTotalRevenue(BigDecimal.valueOf(50000));
        stats.setPendingPayments(BigDecimal.valueOf(10000));

        when(dashboardService.getDashboardStats()).thenReturn(stats);

        mockMvc.perform(get("/dashboard/stats"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.towers").value(3))
                .andExpect(jsonPath("$.data.apartments").value(100))
                .andExpect(jsonPath("$.data.unsoldApartments").value(5));
    }

    @Test
    public void testGetTodaysBookings_Success() throws Exception {
        when(dashboardService.getTodaysBookings()).thenReturn(new ArrayList<>());

        mockMvc.perform(get("/dashboard/bookings/today"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data").isArray());
    }

    @Test
    public void testGetPendingPayments_Success() throws Exception {
        when(dashboardService.getPendingPayments()).thenReturn(new ArrayList<>());

        mockMvc.perform(get("/dashboard/payments/pending"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data").isArray());
    }

    @Test
    public void testGetOpenTickets_Success() throws Exception {
        when(dashboardService.getOpenTickets()).thenReturn(new ArrayList<>());

        mockMvc.perform(get("/dashboard/tickets/open"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data").isArray());
    }

    @Test
    public void testGetUtilityBillsDue_Success() throws Exception {
        when(dashboardService.getUtilityBillsDue()).thenReturn(new ArrayList<>());

        mockMvc.perform(get("/dashboard/bills/utility/due"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data").isArray());
    }
}
