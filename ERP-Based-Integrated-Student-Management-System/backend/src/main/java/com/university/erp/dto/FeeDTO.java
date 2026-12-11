package com.university.erp.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class FeeDTO {

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class FeeStructureCreateRequest {
        private Long studentId;
        private String academicYear;
        private Integer semester;
        private BigDecimal tuitionFee;
        private BigDecimal examFee;
        private BigDecimal libraryFee;
        private BigDecimal labFee;
        private BigDecimal transportFee;
        private BigDecimal hostelFee;
        private BigDecimal otherFee;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class FeeStructureResponse {
        private Long feeStructureId;
        private Long departmentId;
        private String departmentName;
        private String academicYear;
        private Integer semester;
        private BigDecimal tuitionFee;
        private BigDecimal examFee;
        private BigDecimal libraryFee;
        private BigDecimal labFee;
        private BigDecimal transportFee;
        private BigDecimal hostelFee;
        private BigDecimal otherFee;
        private BigDecimal totalFee;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class PaymentRequest {
        private Long studentId;
        private Long feeStructureId;
        private LocalDate paymentDate;
        private BigDecimal amountPaid;
        private String paymentMode;
        private String transactionId;
        private String remarks;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class PaymentResponse {
        private Long paymentId;
        private Long studentId;
        private String studentName;
        private Long feeStructureId;
        private LocalDate paymentDate;
        private BigDecimal amountPaid;
        private String paymentMode;
        private String transactionId;
        private String receiptNumber;
        private String status;
        private String remarks;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class FeeStatusResponse {
        private Long studentId;
        private String studentName;
        private String enrollmentNumber;
        private String departmentName;
        private BigDecimal totalFee;
        private BigDecimal totalPaid;
        private BigDecimal pendingAmount;
        private String feeStatus;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class StudentFeeDetails {
        private Long studentId;
        private String studentName;
        private String enrollmentNumber;
        private String departmentName;
        private List<FeeStructureResponse> feeStructures;
        private List<PaymentResponse> payments;
        private BigDecimal totalFee;
        private BigDecimal totalPaid;
        private BigDecimal pendingAmount;
        private String feeStatus;
    }
}

