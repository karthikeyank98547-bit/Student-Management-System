package com.university.erp.repository;

import com.university.erp.entity.FeePayment;
import com.university.erp.entity.FeePayment.PaymentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FeePaymentRepository extends JpaRepository<FeePayment, Long> {
    List<FeePayment> findByStudentStudentId(Long studentId);
    List<FeePayment> findByStudentStudentIdAndStatus(Long studentId, PaymentStatus status);
    List<FeePayment> findByFeeStructureFeeStructureId(Long feeStructureId);
}

