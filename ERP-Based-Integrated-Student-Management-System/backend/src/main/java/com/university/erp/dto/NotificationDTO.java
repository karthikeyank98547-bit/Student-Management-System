package com.university.erp.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

public class NotificationDTO {

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class CreateRequest {
        @NotBlank(message = "Title is required")
        private String title;
        
        @NotBlank(message = "Message is required")
        private String message;
        
        private Long targetRoleId;
        
        private Long targetDepartmentId;
        
        private Long targetStudentId;
        
        private Long targetFacultyId;
        
        private String priority;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Response {
        private Long notificationId;
        private String title;
        private String message;
        private Long senderId;
        private String senderName;
        private Long targetRoleId;
        private String targetRoleName;
        private Long targetDepartmentId;
        private String targetDepartmentName;
        private Long targetStudentId;
        private String targetStudentName;
        private Long targetFacultyId;
        private String targetFacultyName;
        private String priority;
        private Boolean isRead;
        private String createdAt;
    }
}

