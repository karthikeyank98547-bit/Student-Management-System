package com.university.erp.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;

public class ExamDTO {

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class CreateRequest {
        @NotBlank(message = "Exam name is required")
        private String examName;
        
        @NotNull(message = "Course ID is required")
        private Long courseId;
        
        @NotNull(message = "Exam date is required")
        private LocalDate examDate;
        
        @NotNull(message = "Exam time is required")
        private LocalTime examTime;
        
        @NotNull(message = "Duration is required")
        private Integer durationMinutes;
        
        @NotNull(message = "Total marks is required")
        private Integer totalMarks;
        
        @NotBlank(message = "Academic year is required")
        private String academicYear;
        
        @NotNull(message = "Semester is required")
        private Integer semester;
        
        private String examType;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class UpdateRequest {
        private String examName;
        private LocalDate examDate;
        private LocalTime examTime;
        private Integer durationMinutes;
        private Integer totalMarks;
        private String examType;
        private Boolean isPublished;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Response {
        private Long examId;
        private String examName;
        private Long courseId;
        private String courseName;
        private String courseCode;
        private LocalDate examDate;
        private LocalTime examTime;
        private Integer durationMinutes;
        private Integer totalMarks;
        private String academicYear;
        private Integer semester;
        private String examType;
        private Boolean isPublished;
    }
}

