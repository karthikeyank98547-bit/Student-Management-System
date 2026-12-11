package com.university.erp.service;

import com.university.erp.dto.DepartmentDTO;
import com.university.erp.entity.Department;
import com.university.erp.exception.BadRequestException;
import com.university.erp.exception.ResourceNotFoundException;
import com.university.erp.repository.DepartmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DepartmentService {

    private final DepartmentRepository departmentRepository;

    @Transactional
    public DepartmentDTO.Response createDepartment(DepartmentDTO.CreateRequest request) {
        if (departmentRepository.findByDepartmentCode(request.getDepartmentCode()).isPresent()) {
            throw new BadRequestException("Department code already exists");
        }

        Department department = Department.builder()
                .departmentName(request.getDepartmentName())
                .departmentCode(request.getDepartmentCode())
                .description(request.getDescription())
                .headOfDepartment(request.getHeadOfDepartment())
                .build();

        department = departmentRepository.save(department);
        return mapToResponse(department);
    }

    public DepartmentDTO.Response getDepartmentById(Long id) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found"));
        return mapToResponse(department);
    }

    public List<DepartmentDTO.Response> getAllDepartments() {
        return departmentRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public DepartmentDTO.Response updateDepartment(Long id, DepartmentDTO.UpdateRequest request) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found"));

        if (request.getDepartmentName() != null) {
            department.setDepartmentName(request.getDepartmentName());
        }
        if (request.getDescription() != null) {
            department.setDescription(request.getDescription());
        }
        if (request.getHeadOfDepartment() != null) {
            department.setHeadOfDepartment(request.getHeadOfDepartment());
        }

        department = departmentRepository.save(department);
        return mapToResponse(department);
    }

    @Transactional
    public void deleteDepartment(Long id) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found"));
        departmentRepository.delete(department);
    }

    private DepartmentDTO.Response mapToResponse(Department department) {
        return DepartmentDTO.Response.builder()
                .departmentId(department.getDepartmentId())
                .departmentName(department.getDepartmentName())
                .departmentCode(department.getDepartmentCode())
                .description(department.getDescription())
                .headOfDepartment(department.getHeadOfDepartment())
                .build();
    }
}

