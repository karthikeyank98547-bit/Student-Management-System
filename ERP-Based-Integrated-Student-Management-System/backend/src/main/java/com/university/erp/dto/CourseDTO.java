package com.university.erp.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

public class CourseDTO {

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class CreateRequest {
        @NotBlank(message = "Course name is required")
        private String courseName;
        
        @NotBlank(message = "Course code is required")
        private String courseCode;
        
        @NotNull(message = "Department ID is required")
        private Long departmentId;
        
        @NotNull(message = "Credits are required")
        private Integer credits;
        
        private String description;
        
        @NotNull(message = "Semester is required")
        private Integer semester;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class UpdateRequest {
        private String courseName;
        private Long departmentId;
        private Integer credits;
        private String description;
        private Integer semester;
        private Boolean isActive;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Response {
        private Long courseId;
        private String courseName;
        private String courseCode;
        private Long departmentId;
        private String departmentName;
        private Integer credits;
        private String description;
        private Integer semester;
        private Boolean isActive;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class AssignmentRequest {
        @NotNull(message = "Course ID is required")
        private Long courseId;
        
        @NotNull(message = "Faculty ID is required")
        private Long facultyId;
        
        @NotBlank(message = "Academic year is required")
        private String academicYear;
        
        @NotNull(message = "Semester is required")
        private Integer semester;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class AssignmentResponse {
        private Long assignmentId;
        private Long courseId;
        private String courseName;
        private String courseCode;
        private Long facultyId;
        private String facultyName;
        private String academicYear;
        private Integer semester;
    }
}

