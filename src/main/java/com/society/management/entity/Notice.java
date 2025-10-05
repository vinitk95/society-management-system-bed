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
@Table(name = "notices")
@Data
@EqualsAndHashCode(callSuper = false)
public class Notice {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 200)
    private String title;

    @NotBlank
    @Size(max = 2000)
    private String content;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private NoticeType type;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private NoticePriority priority = NoticePriority.MEDIUM;

    @NotNull
    @Column(name = "publish_date")
    private LocalDateTime publishDate;

    @Column(name = "expiry_date")
    private LocalDateTime expiryDate;

    @Column(name = "is_active")
    private Boolean isActive = true;

    @Column(name = "is_published")
    private Boolean isPublished = false;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public Notice() {}

    public Notice(String title, String content, NoticeType type, LocalDateTime publishDate) {
        this.title = title;
        this.content = content;
        this.type = type;
        this.publishDate = publishDate;
    }

    public enum NoticeType {
        GENERAL, MAINTENANCE, SECURITY, BILLING, EVENT, EMERGENCY
    }

    public enum NoticePriority {
        LOW, MEDIUM, HIGH, URGENT
    }
}
