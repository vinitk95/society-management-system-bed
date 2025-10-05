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
@Table(name = "amenities")
@Data
@EqualsAndHashCode(callSuper = false)
public class Amenity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 100)
    private String name;

    @Size(max = 500)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private AmenityType type;

    @Column(name = "max_capacity")
    private Integer maxCapacity;

    @Column(name = "hourly_rate")
    private BigDecimal hourlyRate;

    @Column(name = "advance_booking_days")
    private Integer advanceBookingDays = 30;

    @Column(name = "booking_duration_hours")
    private Integer bookingDurationHours = 2;

    @Column(name = "is_active")
    private Boolean isActive = true;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // Relationships
    @OneToMany(mappedBy = "amenity", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Set<Booking> bookings = new HashSet<>();

    public Amenity() {}

    public Amenity(String name, String description, AmenityType type, Integer maxCapacity, BigDecimal hourlyRate) {
        this.name = name;
        this.description = description;
        this.type = type;
        this.maxCapacity = maxCapacity;
        this.hourlyRate = hourlyRate;
    }

    public enum AmenityType {
        SWIMMING_POOL, GYM, TENNIS_COURT, BADMINTON_COURT, PARTY_HALL, 
        CONFERENCE_ROOM, LIBRARY, PLAYGROUND, GARDEN, PARKING
    }
}
