package com.university.erp.service;

import com.university.erp.dto.StudentDTO;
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
public class StudentService {

    private final StudentRepository studentRepository;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final DepartmentRepository departmentRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public StudentDTO.Response createStudent(StudentDTO.CreateRequest request) {
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new BadRequestException("Email already exists");
        }

        Role studentRole = roleRepository.findByRoleName("STUDENT")
                .orElseThrow(() -> new ResourceNotFoundException("Student role not found"));

        User user = User.builder()
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(studentRole)
                .isActive(true)
                .build();
        user = userRepository.save(user);

        Department department = departmentRepository.findById(request.getDepartmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Department not found"));

        String enrollmentNumber = "ENR" + System.currentTimeMillis();

        Student student = Student.builder()
                .user(user)
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .dateOfBirth(request.getDateOfBirth())
                .gender(request.getGender())
                .phoneNumber(request.getPhoneNumber())
                .address(request.getAddress())
                .department(department)
                .admissionDate(request.getAdmissionDate())
                .enrollmentNumber(enrollmentNumber)
                .bloodGroup(request.getBloodGroup())
                .emergencyContact(request.getEmergencyContact())
                .build();
        
        student = studentRepository.save(student);
        return mapToResponse(student);
    }

    public StudentDTO.Response getStudentById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));
        return mapToResponse(student);
    }

    public StudentDTO.Response getStudentByUserId(Long userId) {
        Student student = studentRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));
        return mapToResponse(student);
    }

    public List<StudentDTO.Response> getAllStudents() {
        return studentRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<StudentDTO.Response> getStudentsByDepartment(Long departmentId) {
        return studentRepository.findByDepartmentId(departmentId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public StudentDTO.Response updateStudent(Long id, StudentDTO.UpdateRequest request) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));

        if (request.getFirstName() != null) {
            student.setFirstName(request.getFirstName());
        }
        if (request.getLastName() != null) {
            student.setLastName(request.getLastName());
        }
        if (request.getDateOfBirth() != null) {
            student.setDateOfBirth(request.getDateOfBirth());
        }
        if (request.getGender() != null) {
            student.setGender(request.getGender());
        }
        if (request.getPhoneNumber() != null) {
            student.setPhoneNumber(request.getPhoneNumber());
        }
        if (request.getAddress() != null) {
            student.setAddress(request.getAddress());
        }
        if (request.getDepartmentId() != null) {
            Department department = departmentRepository.findById(request.getDepartmentId())
                    .orElseThrow(() -> new ResourceNotFoundException("Department not found"));
            student.setDepartment(department);
        }
        if (request.getBloodGroup() != null) {
            student.setBloodGroup(request.getBloodGroup());
        }
        if (request.getEmergencyContact() != null) {
            student.setEmergencyContact(request.getEmergencyContact());
        }
        if (request.getProfileImage() != null) {
            student.setProfileImage(request.getProfileImage());
        }

        student = studentRepository.save(student);
        return mapToResponse(student);
    }

    @Transactional
    public void deleteStudent(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));
        
        User user = student.getUser();
        studentRepository.delete(student);
        if (user != null) {
            userRepository.delete(user);
        }
    }

    private StudentDTO.Response mapToResponse(Student student) {
        return StudentDTO.Response.builder()
                .studentId(student.getStudentId())
                .userId(student.getUser().getUserId())
                .email(student.getUser().getEmail())
                .firstName(student.getFirstName())
                .lastName(student.getLastName())
                .dateOfBirth(student.getDateOfBirth())
                .gender(student.getGender())
                .phoneNumber(student.getPhoneNumber())
                .address(student.getAddress())
                .departmentId(student.getDepartment().getDepartmentId())
                .departmentName(student.getDepartment().getDepartmentName())
                .admissionDate(student.getAdmissionDate())
                .enrollmentNumber(student.getEnrollmentNumber())
                .profileImage(student.getProfileImage())
                .bloodGroup(student.getBloodGroup())
                .emergencyContact(student.getEmergencyContact())
                .build();
    }
}

