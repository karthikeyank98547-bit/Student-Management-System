package com.university.erp.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "fee_structures", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"department_id", "academic_year", "semester"})
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FeeStructure {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "fee_structure_id")
    private Long feeStructureId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id", nullable = false)
    private Department department;

    @Column(name = "academic_year", nullable = false, length = 20)
    private String academicYear;

    @Column(name = "semester", nullable = false)
    private Integer semester;

    @Column(name = "tuition_fee", nullable = false, precision = 12, scale = 2)
    private BigDecimal tuitionFee;

    @Column(name = "exam_fee", precision = 10, scale = 2)
    private BigDecimal examFee = BigDecimal.ZERO;

    @Column(name = "library_fee", precision = 10, scale = 2)
    private BigDecimal libraryFee = BigDecimal.ZERO;

    @Column(name = "lab_fee", precision = 10, scale = 2)
    private BigDecimal labFee = BigDecimal.ZERO;

    @Column(name = "transport_fee", precision = 10, scale = 2)
    private BigDecimal transportFee = BigDecimal.ZERO;

    @Column(name = "hostel_fee", precision = 10, scale = 2)
    private BigDecimal hostelFee = BigDecimal.ZERO;

    @Column(name = "other_fee", precision = 10, scale = 2)
    private BigDecimal otherFee = BigDecimal.ZERO;

    @Column(name = "total_fee", nullable = false, precision = 12, scale = 2)
    private BigDecimal totalFee;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
        calculateTotalFee();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
        calculateTotalFee();
    }

    private void calculateTotalFee() {
        this.totalFee = tuitionFee
            .add(examFee != null ? examFee : BigDecimal.ZERO)
            .add(libraryFee != null ? libraryFee : BigDecimal.ZERO)
            .add(labFee != null ? labFee : BigDecimal.ZERO)
            .add(transportFee != null ? transportFee : BigDecimal.ZERO)
            .add(hostelFee != null ? hostelFee : BigDecimal.ZERO)
            .add(otherFee != null ? otherFee : BigDecimal.ZERO);
    }
}

