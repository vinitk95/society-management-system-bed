package com.society.management.dto;

import java.math.BigDecimal;

public class DashboardStatsDTO {
    
    private Long towers;
    private Long unsoldApartments;
    private Long apartments;
    private Long owners;
    private Long tenants;
    private Long maintenanceDues;
    private BigDecimal totalRevenue;
    private BigDecimal pendingPayments;
    private Long openTickets;
    private Long todayBookings;
    
    public DashboardStatsDTO() {}
    
    public DashboardStatsDTO(Long towers, Long unsoldApartments, Long apartments, Long owners, Long tenants, Long maintenanceDues) {
        this.towers = towers;
        this.unsoldApartments = unsoldApartments;
        this.apartments = apartments;
        this.owners = owners;
        this.tenants = tenants;
        this.maintenanceDues = maintenanceDues;
    }
    
    // Getters and Setters
    public Long getTowers() {
        return towers;
    }
    
    public void setTowers(Long towers) {
        this.towers = towers;
    }
    
    public Long getUnsoldApartments() {
        return unsoldApartments;
    }
    
    public void setUnsoldApartments(Long unsoldApartments) {
        this.unsoldApartments = unsoldApartments;
    }
    
    public Long getApartments() {
        return apartments;
    }
    
    public void setApartments(Long apartments) {
        this.apartments = apartments;
    }
    
    public Long getOwners() {
        return owners;
    }
    
    public void setOwners(Long owners) {
        this.owners = owners;
    }
    
    public Long getTenants() {
        return tenants;
    }
    
    public void setTenants(Long tenants) {
        this.tenants = tenants;
    }
    
    public Long getMaintenanceDues() {
        return maintenanceDues;
    }
    
    public void setMaintenanceDues(Long maintenanceDues) {
        this.maintenanceDues = maintenanceDues;
    }
    
    public BigDecimal getTotalRevenue() {
        return totalRevenue;
    }
    
    public void setTotalRevenue(BigDecimal totalRevenue) {
        this.totalRevenue = totalRevenue;
    }
    
    public BigDecimal getPendingPayments() {
        return pendingPayments;
    }
    
    public void setPendingPayments(BigDecimal pendingPayments) {
        this.pendingPayments = pendingPayments;
    }
    
    public Long getOpenTickets() {
        return openTickets;
    }
    
    public void setOpenTickets(Long openTickets) {
        this.openTickets = openTickets;
    }
    
    public Long getTodayBookings() {
        return todayBookings;
    }
    
    public void setTodayBookings(Long todayBookings) {
        this.todayBookings = todayBookings;
    }
}
