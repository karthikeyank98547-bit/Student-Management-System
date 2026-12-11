package com.university.erp.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

public class DepartmentDTO {

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class CreateRequest {
        @NotBlank(message = "Department name is required")
        private String departmentName;
        
        @NotBlank(message = "Department code is required")
        private String departmentCode;
        
        private String description;
        
        private String headOfDepartment;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class UpdateRequest {
        private String departmentName;
        private String description;
        private String headOfDepartment;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Response {
        private Long departmentId;
        private String departmentName;
        private String departmentCode;
        private String description;
        private String headOfDepartment;
    }
}

