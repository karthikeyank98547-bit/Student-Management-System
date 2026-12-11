package com.university.erp.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

public class ResultDTO {

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class CreateRequest {
        @NotNull(message = "Student ID is required")
        private Long studentId;
        
        @NotNull(message = "Exam ID is required")
        private Long examId;
        
        @NotNull(message = "Marks obtained is required")
        private BigDecimal marksObtained;
        
        private String grade;
        
        private String remarks;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class UpdateRequest {
        private BigDecimal marksObtained;
        private String grade;
        private String remarks;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Response {
        private Long resultId;
        private Long studentId;
        private String studentName;
        private String enrollmentNumber;
        private Long examId;
        private String examName;
        private Long courseId;
        private String courseName;
        private BigDecimal marksObtained;
        private Integer totalMarks;
        private String grade;
        private String remarks;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class StudentResultResponse {
        private Long examId;
        private String examName;
        private String courseName;
        private String courseCode;
        private BigDecimal marksObtained;
        private Integer totalMarks;
        private String grade;
        private String remarks;
    }
}

