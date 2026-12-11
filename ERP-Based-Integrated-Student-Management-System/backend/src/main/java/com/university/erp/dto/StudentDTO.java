package com.university.erp.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

public class StudentDTO {

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class CreateRequest {
        @NotBlank(message = "First name is required")
        private String firstName;
        
        @NotBlank(message = "Last name is required")
        private String lastName;
        
        @NotNull(message = "Date of birth is required")
        private LocalDate dateOfBirth;
        
        private String gender;
        
        private String phoneNumber;
        
        private String address;
        
        @NotNull(message = "Department ID is required")
        private Long departmentId;
        
        @NotNull(message = "Admission date is required")
        private LocalDate admissionDate;
        
        private String email;
        
        private String password;
        
        private String bloodGroup;
        
        private String emergencyContact;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class UpdateRequest {
        private String firstName;
        private String lastName;
        private LocalDate dateOfBirth;
        private String gender;
        private String phoneNumber;
        private String address;
        private Long departmentId;
        private String bloodGroup;
        private String emergencyContact;
        private String profileImage;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Response {
        private Long studentId;
        private Long userId;
        private String email;
        private String firstName;
        private String lastName;
        private LocalDate dateOfBirth;
        private String gender;
        private String phoneNumber;
        private String address;
        private Long departmentId;
        private String departmentName;
        private LocalDate admissionDate;
        private String enrollmentNumber;
        private String profileImage;
        private String bloodGroup;
        private String emergencyContact;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class DashboardResponse {
        private Long studentId;
        private String enrollmentNumber;
        private String firstName;
        private String lastName;
        private String email;
        private String departmentName;
        private Integer enrolledCourses;
        private Double attendancePercentage;
    }
}

