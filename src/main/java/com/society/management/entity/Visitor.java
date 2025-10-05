package com.society.management.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import javax.persistence.*;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.time.LocalDateTime;

@Entity
@Table(name = "visitors")
@Data
@EqualsAndHashCode(callSuper = false)
public class Visitor {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @NotBlank
    @Size(max = 100)
    @Column(name = "visitor_name")
    private String visitorName;

    @NotBlank
    @Size(max = 15)
    @Column(name = "visitor_phone")
    private String visitorPhone;

    @Size(max = 200)
    @Column(name = "visitor_address")
    private String visitorAddress;

    @Size(max = 20)
    @Column(name = "id_proof_type")
    private String idProofType;

    @Size(max = 50)
    @Column(name = "id_proof_number")
    private String idProofNumber;

    @NotNull
    @Column(name = "visit_date")
    private LocalDateTime visitDate;

    @Column(name = "check_in_time")
    private LocalDateTime checkInTime;

    @Column(name = "check_out_time")
    private LocalDateTime checkOutTime;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private VisitorStatus status = VisitorStatus.PENDING;

    @Size(max = 500)
    private String purpose;

    @Size(max = 500)
    private String notes;

    @Column(name = "is_active")
    private Boolean isActive = true;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public Visitor() {}

    public Visitor(User user, String visitorName, String visitorPhone, LocalDateTime visitDate, String purpose) {
        this.user = user;
        this.visitorName = visitorName;
        this.visitorPhone = visitorPhone;
        this.visitDate = visitDate;
        this.purpose = purpose;
    }

    public enum VisitorStatus {
        PENDING, APPROVED, CHECKED_IN, CHECKED_OUT, REJECTED
    }
}
