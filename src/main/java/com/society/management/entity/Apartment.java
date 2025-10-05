package com.society.management.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import javax.persistence.*;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "apartments")
@Data
@EqualsAndHashCode(callSuper = false)
public class Apartment {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tower_id", nullable = false)
    private Tower tower;

    @NotNull
    @Column(name = "floor_number")
    private Integer floorNumber;

    @NotBlank
    @Size(max = 10)
    private String unit;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private ApartmentType type;

    @NotNull
    @Column(name = "area_sqft")
    private BigDecimal areaSqft;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private ApartmentStatus status = ApartmentStatus.VACANT;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "owner_id")
    private User owner;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tenant_id")
    private User tenant;

    @Column(name = "monthly_rent")
    private BigDecimal monthlyRent;

    @Column(name = "maintenance_fee")
    private BigDecimal maintenanceFee;

    @Column(name = "is_active")
    private Boolean isActive = true;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // Relationships
    @OneToMany(mappedBy = "apartment", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Set<Bill> bills = new HashSet<>();

    @OneToMany(mappedBy = "apartment", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Set<Ticket> tickets = new HashSet<>();

    public Apartment() {}

    public Apartment(Tower tower, Integer floorNumber, String unit, ApartmentType type, BigDecimal areaSqft) {
        this.tower = tower;
        this.floorNumber = floorNumber;
        this.unit = unit;
        this.type = type;
        this.areaSqft = areaSqft;
    }

    public enum ApartmentType {
        ONE_BHK, TWO_BHK, THREE_BHK, PENTHOUSE
    }

    public enum ApartmentStatus {
        OCCUPIED, VACANT, MAINTENANCE
    }
}
