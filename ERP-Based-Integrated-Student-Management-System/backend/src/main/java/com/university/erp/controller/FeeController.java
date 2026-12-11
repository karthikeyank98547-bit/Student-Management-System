package com.university.erp.controller;

import com.university.erp.dto.FeeDTO;
import com.university.erp.service.FeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/fees")
@RequiredArgsConstructor
public class FeeController {

    private final FeeService feeService;

    @PostMapping("/structure")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<FeeDTO.FeeStructureResponse> createFeeStructure(@Valid @RequestBody FeeDTO.FeeStructureCreateRequest request) {
        return ResponseEntity.ok(feeService.createFeeStructure(request));
    }

    @GetMapping("/structure")
    public ResponseEntity<List<FeeDTO.FeeStructureResponse>> getAllFeeStructures() {
        return ResponseEntity.ok(feeService.getAllFeeStructures());
    }

    @GetMapping("/structure/{id}")
    public ResponseEntity<FeeDTO.FeeStructureResponse> getFeeStructureById(@PathVariable Long id) {
        return ResponseEntity.ok(feeService.getFeeStructureById(id));
    }

    @PostMapping("/payment")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<FeeDTO.PaymentResponse> recordPayment(@Valid @RequestBody FeeDTO.PaymentRequest request) {
        return ResponseEntity.ok(feeService.recordPayment(request));
    }

    @GetMapping("/student/{studentId}/payments")
    public ResponseEntity<List<FeeDTO.PaymentResponse>> getPaymentsByStudent(@PathVariable Long studentId) {
        return ResponseEntity.ok(feeService.getPaymentsByStudent(studentId));
    }

    @GetMapping("/student/{studentId}/status")
    public ResponseEntity<FeeDTO.FeeStatusResponse> getFeeStatus(@PathVariable Long studentId) {
        return ResponseEntity.ok(feeService.getFeeStatus(studentId));
    }
}

