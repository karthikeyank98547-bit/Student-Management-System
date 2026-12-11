package com.university.erp.service;

import com.university.erp.entity.FeePayment;
import com.university.erp.entity.FeePayment.PaymentMode;
import com.university.erp.entity.FeePayment.PaymentStatus;
import com.university.erp.entity.FeeStructure;
import com.university.erp.entity.Student;
import com.university.erp.repository.FeePaymentRepository;
import com.university.erp.repository.FeeStructureRepository;
import com.university.erp.repository.StudentRepository;
import com.university.erp.dto.FeeDTO;
import com.university.erp.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FeeService {

    private final FeeStructureRepository feeStructureRepository;
    private final FeePaymentRepository feePaymentRepository;
    private final StudentRepository studentRepository;

    @Transactional
    public FeeDTO.FeeStructureResponse createFeeStructure(FeeDTO.FeeStructureCreateRequest request) {
        var student = studentRepository.findById(request.getStudentId())
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));
        
        var department = student.getDepartment();

        BigDecimal totalFee = request.getTuitionFee()
                .add(request.getExamFee() != null ? request.getExamFee() : BigDecimal.ZERO)
                .add(request.getLibraryFee() != null ? request.getLibraryFee() : BigDecimal.ZERO)
                .add(request.getLabFee() != null ? request.getLabFee() : BigDecimal.ZERO)
                .add(request.getTransportFee() != null ? request.getTransportFee() : BigDecimal.ZERO)
                .add(request.getHostelFee() != null ? request.getHostelFee() : BigDecimal.ZERO)
                .add(request.getOtherFee() != null ? request.getOtherFee() : BigDecimal.ZERO);

        FeeStructure feeStructure = FeeStructure.builder()
                .department(department)
                .academicYear(request.getAcademicYear())
                .semester(request.getSemester())
                .tuitionFee(request.getTuitionFee())
                .examFee(request.getExamFee() != null ? request.getExamFee() : BigDecimal.ZERO)
                .libraryFee(request.getLibraryFee() != null ? request.getLibraryFee() : BigDecimal.ZERO)
                .labFee(request.getLabFee() != null ? request.getLabFee() : BigDecimal.ZERO)
                .transportFee(request.getTransportFee() != null ? request.getTransportFee() : BigDecimal.ZERO)
                .hostelFee(request.getHostelFee() != null ? request.getHostelFee() : BigDecimal.ZERO)
                .otherFee(request.getOtherFee() != null ? request.getOtherFee() : BigDecimal.ZERO)
                .totalFee(totalFee)
                .build();

        feeStructure = feeStructureRepository.save(feeStructure);
        return mapToFeeStructureResponse(feeStructure);
    }

    public List<FeeDTO.FeeStructureResponse> getAllFeeStructures() {
        return feeStructureRepository.findAll().stream()
                .map(this::mapToFeeStructureResponse)
                .collect(Collectors.toList());
    }

    public FeeDTO.FeeStructureResponse getFeeStructureById(Long id) {
        FeeStructure feeStructure = feeStructureRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Fee structure not found"));
        return mapToFeeStructureResponse(feeStructure);
    }

    @Transactional
    public FeeDTO.PaymentResponse recordPayment(FeeDTO.PaymentRequest request) {
        Student student = studentRepository.findById(request.getStudentId())
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));
        
        FeeStructure feeStructure = feeStructureRepository.findById(request.getFeeStructureId())
                .orElseThrow(() -> new ResourceNotFoundException("Fee structure not found"));

        String receiptNumber = "RCP-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        PaymentMode paymentMode = request.getPaymentMode() != null ? 
                PaymentMode.valueOf(request.getPaymentMode()) : PaymentMode.CASH;

        FeePayment payment = FeePayment.builder()
                .student(student)
                .feeStructure(feeStructure)
                .paymentDate(request.getPaymentDate())
                .amountPaid(request.getAmountPaid())
                .paymentMode(paymentMode)
                .transactionId(request.getTransactionId())
                .receiptNumber(receiptNumber)
                .status(PaymentStatus.COMPLETED)
                .remarks(request.getRemarks())
                .build();

        payment = feePaymentRepository.save(payment);
        return mapToPaymentResponse(payment);
    }

    public List<FeeDTO.PaymentResponse> getStudentPayments(Long studentId) {
        return feePaymentRepository.findByStudentStudentId(studentId).stream()
                .map(this::mapToPaymentResponse)
                .collect(Collectors.toList());
    }

    public FeeDTO.FeeStatusResponse getFeeStatus(Long studentId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));

        List<FeeStructure> feeStructures = feeStructureRepository
                .findByDepartmentDepartmentId(student.getDepartment().getDepartmentId());

        BigDecimal totalFee = feeStructures.stream()
                .map(FeeStructure::getTotalFee)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        List<FeePayment> payments = feePaymentRepository.findByStudentStudentIdAndStatus(
                studentId, PaymentStatus.COMPLETED);

        BigDecimal totalPaid = payments.stream()
                .map(FeePayment::getAmountPaid)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal pendingAmount = totalFee.subtract(totalPaid);

        return FeeDTO.FeeStatusResponse.builder()
                .studentId(studentId)
                .studentName(student.getFirstName() + " " + student.getLastName())
                .enrollmentNumber(student.getEnrollmentNumber())
                .departmentName(student.getDepartment().getDepartmentName())
                .totalFee(totalFee)
                .totalPaid(totalPaid)
                .pendingAmount(pendingAmount)
                .feeStatus(pendingAmount.compareTo(BigDecimal.ZERO) <= 0 ? "PAID" : "PENDING")
                .build();
    }

    private FeeDTO.FeeStructureResponse mapToFeeStructureResponse(FeeStructure feeStructure) {
        return FeeDTO.FeeStructureResponse.builder()
                .feeStructureId(feeStructure.getFeeStructureId())
                .departmentId(feeStructure.getDepartment().getDepartmentId())
                .departmentName(feeStructure.getDepartment().getDepartmentName())
                .academicYear(feeStructure.getAcademicYear())
                .semester(feeStructure.getSemester())
                .tuitionFee(feeStructure.getTuitionFee())
                .examFee(feeStructure.getExamFee())
                .libraryFee(feeStructure.getLibraryFee())
                .labFee(feeStructure.getLabFee())
                .transportFee(feeStructure.getTransportFee())
                .hostelFee(feeStructure.getHostelFee())
                .otherFee(feeStructure.getOtherFee())
                .totalFee(feeStructure.getTotalFee())
                .build();
    }

    private FeeDTO.PaymentResponse mapToPaymentResponse(FeePayment payment) {
        return FeeDTO.PaymentResponse.builder()
                .paymentId(payment.getPaymentId())
                .studentId(payment.getStudent().getStudentId())
                .studentName(payment.getStudent().getFirstName() + " " + payment.getStudent().getLastName())
                .feeStructureId(payment.getFeeStructure().getFeeStructureId())
                .paymentDate(payment.getPaymentDate())
                .amountPaid(payment.getAmountPaid())
                .paymentMode(payment.getPaymentMode().name())
                .transactionId(payment.getTransactionId())
                .receiptNumber(payment.getReceiptNumber())
                .status(payment.getStatus().name())
                .remarks(payment.getRemarks())
                .build();
    }
}

