package com.society.management.repository;

import com.society.management.entity.Notice;
import com.society.management.entity.Notice.NoticeType;
import com.society.management.entity.Notice.NoticePriority;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface NoticeRepository extends JpaRepository<Notice, Long> {
    
    List<Notice> findByType(NoticeType type);
    
    List<Notice> findByPriority(NoticePriority priority);
    
    List<Notice> findByIsActiveTrue();
    
    List<Notice> findByIsPublishedTrue();
    
    @Query("SELECT n FROM Notice n WHERE n.isPublished = true AND n.isActive = true ORDER BY n.publishDate DESC")
    List<Notice> findPublishedNotices();
    
    @Query("SELECT n FROM Notice n WHERE n.type = :type AND n.isPublished = true AND n.isActive = true ORDER BY n.publishDate DESC")
    List<Notice> findPublishedNoticesByType(@Param("type") NoticeType type);
    
    @Query("SELECT n FROM Notice n WHERE n.priority = :priority AND n.isPublished = true AND n.isActive = true ORDER BY n.publishDate DESC")
    List<Notice> findPublishedNoticesByPriority(@Param("priority") NoticePriority priority);
    
    @Query("SELECT n FROM Notice n WHERE n.publishDate >= :startDate AND n.publishDate <= :endDate AND n.isActive = true ORDER BY n.publishDate DESC")
    List<Notice> findByDateRange(@Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);
    
    @Query("SELECT n FROM Notice n WHERE n.expiryDate > :currentDate AND n.isPublished = true AND n.isActive = true ORDER BY n.publishDate DESC")
    List<Notice> findActiveNotices(@Param("currentDate") LocalDateTime currentDate);
    
    @Query("SELECT COUNT(n) FROM Notice n WHERE n.isPublished = true AND n.isActive = true")
    Long countPublishedNotices();
}
