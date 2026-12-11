package com.university.erp.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

public class FacultyDTO {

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
        
        private String designation;
        
        private String qualification;
        
        private Integer experienceYears;
        
        @NotNull(message = "Date of joining is required")
        private LocalDate dateOfJoining;
        
        private String email;
        
        private String password;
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
        private String designation;
        private String qualification;
        private Integer experienceYears;
        private String profileImage;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Response {
        private Long facultyId;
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
        private String designation;
        private String qualification;
        private Integer experienceYears;
        private LocalDate dateOfJoining;
        private String employeeId;
        private String profileImage;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class DashboardResponse {
        private Long facultyId;
        private String employeeId;
        private String firstName;
        private String lastName;
        private String departmentName;
        private Integer assignedCourses;
        private Integer createdExams;
    }
}

