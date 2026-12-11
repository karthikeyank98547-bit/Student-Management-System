package com.university.erp.service;

import com.university.erp.dto.FacultyDTO;
import com.university.erp.entity.*;
import com.university.erp.exception.BadRequestException;
import com.university.erp.exception.ResourceNotFoundException;
import com.university.erp.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FacultyService {

    private final FacultyRepository facultyRepository;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final DepartmentRepository departmentRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public FacultyDTO.Response createFaculty(FacultyDTO.CreateRequest request) {
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new BadRequestException("Email already exists");
        }

        Role facultyRole = roleRepository.findByRoleName("FACULTY")
                .orElseThrow(() -> new ResourceNotFoundException("Faculty role not found"));

        User user = User.builder()
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(facultyRole)
                .isActive(true)
                .build();
        user = userRepository.save(user);

        Department department = departmentRepository.findById(request.getDepartmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Department not found"));

        String employeeId = "EMP" + System.currentTimeMillis();

        Faculty faculty = Faculty.builder()
                .user(user)
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .dateOfBirth(request.getDateOfBirth())
                .gender(request.getGender())
                .phoneNumber(request.getPhoneNumber())
                .address(request.getAddress())
                .department(department)
                .designation(request.getDesignation())
                .qualification(request.getQualification())
                .experienceYears(request.getExperienceYears())
                .dateOfJoining(request.getDateOfJoining())
                .employeeId(employeeId)
                .build();
        
        faculty = facultyRepository.save(faculty);
        return mapToResponse(faculty);
    }

    public FacultyDTO.Response getFacultyById(Long id) {
        Faculty faculty = facultyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Faculty not found"));
        return mapToResponse(faculty);
    }

    public FacultyDTO.Response getFacultyByUserId(Long userId) {
        Faculty faculty = facultyRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Faculty not found"));
        return mapToResponse(faculty);
    }

    public List<FacultyDTO.Response> getAllFaculty() {
        return facultyRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<FacultyDTO.Response> getFacultyByDepartment(Long departmentId) {
        return facultyRepository.findByDepartmentId(departmentId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public FacultyDTO.Response updateFaculty(Long id, FacultyDTO.UpdateRequest request) {
        Faculty faculty = facultyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Faculty not found"));

        if (request.getFirstName() != null) {
            faculty.setFirstName(request.getFirstName());
        }
        if (request.getLastName() != null) {
            faculty.setLastName(request.getLastName());
        }
        if (request.getDateOfBirth() != null) {
            faculty.setDateOfBirth(request.getDateOfBirth());
        }
        if (request.getGender() != null) {
            faculty.setGender(request.getGender());
        }
        if (request.getPhoneNumber() != null) {
            faculty.setPhoneNumber(request.getPhoneNumber());
        }
        if (request.getAddress() != null) {
            faculty.setAddress(request.getAddress());
        }
        if (request.getDepartmentId() != null) {
            Department department = departmentRepository.findById(request.getDepartmentId())
                    .orElseThrow(() -> new ResourceNotFoundException("Department not found"));
            faculty.setDepartment(department);
        }
        if (request.getDesignation() != null) {
            faculty.setDesignation(request.getDesignation());
        }
        if (request.getQualification() != null) {
            faculty.setQualification(request.getQualification());
        }
        if (request.getExperienceYears() != null) {
            faculty.setExperienceYears(request.getExperienceYears());
        }
        if (request.getProfileImage() != null) {
            faculty.setProfileImage(request.getProfileImage());
        }

        faculty = facultyRepository.save(faculty);
        return mapToResponse(faculty);
    }

    @Transactional
    public void deleteFaculty(Long id) {
        Faculty faculty = facultyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Faculty not found"));
        
        User user = faculty.getUser();
        facultyRepository.delete(faculty);
        if (user != null) {
            userRepository.delete(user);
        }
    }

    private FacultyDTO.Response mapToResponse(Faculty faculty) {
        return FacultyDTO.Response.builder()
                .facultyId(faculty.getFacultyId())
                .userId(faculty.getUser().getUserId())
                .email(faculty.getUser().getEmail())
                .firstName(faculty.getFirstName())
                .lastName(faculty.getLastName())
                .dateOfBirth(faculty.getDateOfBirth())
                .gender(faculty.getGender())
                .phoneNumber(faculty.getPhoneNumber())
                .address(faculty.getAddress())
                .departmentId(faculty.getDepartment().getDepartmentId())
                .departmentName(faculty.getDepartment().getDepartmentName())
                .designation(faculty.getDesignation())
                .qualification(faculty.getQualification())
                .experienceYears(faculty.getExperienceYears())
                .dateOfJoining(faculty.getDateOfJoining())
                .employeeId(faculty.getEmployeeId())
                .profileImage(faculty.getProfileImage())
                .build();
    }
}

