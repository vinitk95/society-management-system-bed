package com.society.management.service;

import com.society.management.entity.Notice;
import com.society.management.entity.Notice.NoticePriority;
import com.society.management.entity.Notice.NoticeType;
import com.society.management.repository.NoticeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class NoticeService {
    
    @Autowired
    private NoticeRepository noticeRepository;
    
    public List<Notice> getAllNotices() {
        return noticeRepository.findByIsActiveTrue();
    }
    
    public Optional<Notice> getNoticeById(Long id) {
        return noticeRepository.findById(id);
    }
    
    public List<Notice> getPublishedNotices() {
        return noticeRepository.findPublishedNotices();
    }
    
    public List<Notice> getNoticesByType(NoticeType type) {
        return noticeRepository.findPublishedNoticesByType(type);
    }
    
    public List<Notice> getNoticesByPriority(NoticePriority priority) {
        return noticeRepository.findPublishedNoticesByPriority(priority);
    }
    
    public List<Notice> getNoticesByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        return noticeRepository.findByDateRange(startDate, endDate);
    }
    
    public List<Notice> getActiveNotices() {
        LocalDateTime now = LocalDateTime.now();
        return noticeRepository.findActiveNotices(now);
    }
    
    public Notice createNotice(String title, String content, NoticeType type, 
                             NoticePriority priority, LocalDateTime publishDate, LocalDateTime expiryDate) {
        Notice notice = new Notice(title, content, type, publishDate);
        notice.setPriority(priority);
        notice.setExpiryDate(expiryDate);
        notice.setIsActive(true);
        notice.setIsPublished(false);
        
        return noticeRepository.save(notice);
    }
    
    public Notice updateNotice(Long id, String title, String content, NoticeType type,
                             NoticePriority priority, LocalDateTime publishDate, LocalDateTime expiryDate) {
        Notice notice = noticeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notice not found with id: " + id));
        
        if (title != null) {
            notice.setTitle(title);
        }
        
        if (content != null) {
            notice.setContent(content);
        }
        
        if (type != null) {
            notice.setType(type);
        }
        
        if (priority != null) {
            notice.setPriority(priority);
        }
        
        if (publishDate != null) {
            notice.setPublishDate(publishDate);
        }
        
        if (expiryDate != null) {
            notice.setExpiryDate(expiryDate);
        }
        
        return noticeRepository.save(notice);
    }
    
    public Notice publishNotice(Long id) {
        Notice notice = noticeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notice not found with id: " + id));
        
        notice.setIsPublished(true);
        return noticeRepository.save(notice);
    }
    
    public Notice unpublishNotice(Long id) {
        Notice notice = noticeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notice not found with id: " + id));
        
        notice.setIsPublished(false);
        return noticeRepository.save(notice);
    }
    
    public void deleteNotice(Long id) {
        Notice notice = noticeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notice not found with id: " + id));
        
        notice.setIsActive(false);
        noticeRepository.save(notice);
    }
}
