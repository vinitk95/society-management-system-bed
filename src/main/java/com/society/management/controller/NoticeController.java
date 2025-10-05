package com.society.management.controller;

import com.society.management.entity.Notice;
import com.society.management.entity.Notice.NoticePriority;
import com.society.management.entity.Notice.NoticeType;
import com.society.management.service.NoticeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/notices")
public class NoticeController {
    
    @Autowired
    private NoticeService noticeService;
    
    // Get all notices
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllNotices() {
        try {
            List<Notice> notices = noticeService.getAllNotices();
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", notices);
            response.put("message", "Notices retrieved successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Get published notices
    @GetMapping("/published")
    public ResponseEntity<Map<String, Object>> getPublishedNotices() {
        try {
            List<Notice> notices = noticeService.getPublishedNotices();
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", notices);
            response.put("message", "Published notices retrieved successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Get active notices
    @GetMapping("/active")
    public ResponseEntity<Map<String, Object>> getActiveNotices() {
        try {
            List<Notice> notices = noticeService.getActiveNotices();
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", notices);
            response.put("message", "Active notices retrieved successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Get notice by ID
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getNoticeById(@PathVariable Long id) {
        try {
            Optional<Notice> notice = noticeService.getNoticeById(id);
            Map<String, Object> response = new HashMap<>();
            if (notice.isPresent()) {
                response.put("success", true);
                response.put("data", notice.get());
                response.put("message", "Notice retrieved successfully");
                return ResponseEntity.ok(response);
            } else {
                response.put("success", false);
                response.put("error", "Notice not found");
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Get notices by type
    @GetMapping("/type/{type}")
    public ResponseEntity<Map<String, Object>> getNoticesByType(@PathVariable NoticeType type) {
        try {
            List<Notice> notices = noticeService.getNoticesByType(type);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", notices);
            response.put("message", "Notices by type retrieved successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Get notices by priority
    @GetMapping("/priority/{priority}")
    public ResponseEntity<Map<String, Object>> getNoticesByPriority(@PathVariable NoticePriority priority) {
        try {
            List<Notice> notices = noticeService.getNoticesByPriority(priority);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", notices);
            response.put("message", "Notices by priority retrieved successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Get notices by date range
    @GetMapping("/date-range")
    public ResponseEntity<Map<String, Object>> getNoticesByDateRange(@RequestParam String startDate, @RequestParam String endDate) {
        try {
            LocalDateTime startDateTime = LocalDateTime.parse(startDate);
            LocalDateTime endDateTime = LocalDateTime.parse(endDate);
            List<Notice> notices = noticeService.getNoticesByDateRange(startDateTime, endDateTime);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", notices);
            response.put("message", "Notices by date range retrieved successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Create notice
    @PostMapping
    public ResponseEntity<Map<String, Object>> createNotice(@RequestParam String title,
                                                          @RequestParam String content,
                                                          @RequestParam NoticeType type,
                                                          @RequestParam(required = false) NoticePriority priority,
                                                          @RequestParam String publishDate,
                                                          @RequestParam(required = false) String expiryDate) {
        try {
            LocalDateTime publishDateTime = LocalDateTime.parse(publishDate);
            LocalDateTime expiryDateTime = null;
            if (expiryDate != null) {
                expiryDateTime = LocalDateTime.parse(expiryDate);
            }
            
            Notice notice = noticeService.createNotice(title, content, type, priority, publishDateTime, expiryDateTime);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", notice);
            response.put("message", "Notice created successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Update notice
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateNotice(@PathVariable Long id,
                                                          @RequestParam(required = false) String title,
                                                          @RequestParam(required = false) String content,
                                                          @RequestParam(required = false) NoticeType type,
                                                          @RequestParam(required = false) NoticePriority priority,
                                                          @RequestParam(required = false) String publishDate,
                                                          @RequestParam(required = false) String expiryDate) {
        try {
            LocalDateTime publishDateTime = null;
            LocalDateTime expiryDateTime = null;
            
            if (publishDate != null) {
                publishDateTime = LocalDateTime.parse(publishDate);
            }
            if (expiryDate != null) {
                expiryDateTime = LocalDateTime.parse(expiryDate);
            }
            
            Notice notice = noticeService.updateNotice(id, title, content, type, priority, publishDateTime, expiryDateTime);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", notice);
            response.put("message", "Notice updated successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Publish notice
    @PostMapping("/{id}/publish")
    public ResponseEntity<Map<String, Object>> publishNotice(@PathVariable Long id) {
        try {
            Notice notice = noticeService.publishNotice(id);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", notice);
            response.put("message", "Notice published successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Unpublish notice
    @PostMapping("/{id}/unpublish")
    public ResponseEntity<Map<String, Object>> unpublishNotice(@PathVariable Long id) {
        try {
            Notice notice = noticeService.unpublishNotice(id);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", notice);
            response.put("message", "Notice unpublished successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Delete notice
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteNotice(@PathVariable Long id) {
        try {
            noticeService.deleteNotice(id);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Notice deleted successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
}
