 package com.university.erp.service;

import com.university.erp.dto.CourseDTO;
import com.university.erp.entity.*;
import com.university.erp.exception.BadRequestException;
import com.university.erp.exception.ResourceNotFoundException;
import com.university.erp.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;
    private final DepartmentRepository departmentRepository;
    private final FacultyRepository facultyRepository;
    private final CourseAssignmentRepository courseAssignmentRepository;

    @Transactional
    public CourseDTO.Response createCourse(CourseDTO.CreateRequest request) {
        if (courseRepository.findByCourseCode(request.getCourseCode()).isPresent()) {
            throw new BadRequestException("Course code already exists");
        }

        Department department = departmentRepository.findById(request.getDepartmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Department not found"));

        Course course = Course.builder()
                .courseName(request.getCourseName())
                .courseCode(request.getCourseCode())
                .department(department)
                .credits(request.getCredits())
                .description(request.getDescription())
                .semester(request.getSemester())
                .isActive(true)
                .build();

        course = courseRepository.save(course);
        return mapToResponse(course);
    }

    public CourseDTO.Response getCourseById(Long id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));
        return mapToResponse(course);
    }

    public List<CourseDTO.Response> getAllCourses() {
        return courseRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<CourseDTO.Response> getCoursesByDepartment(Long departmentId) {
        return courseRepository.findByDepartmentId(departmentId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public CourseDTO.Response updateCourse(Long id, CourseDTO.UpdateRequest request) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));

        if (request.getCourseName() != null) {
            course.setCourseName(request.getCourseName());
        }
        if (request.getDepartmentId() != null) {
            Department department = departmentRepository.findById(request.getDepartmentId())
                    .orElseThrow(() -> new ResourceNotFoundException("Department not found"));
            course.setDepartment(department);
        }
        if (request.getCredits() != null) {
            course.setCredits(request.getCredits());
        }
        if (request.getDescription() != null) {
            course.setDescription(request.getDescription());
        }
        if (request.getSemester() != null) {
            course.setSemester(request.getSemester());
        }
        if (request.getIsActive() != null) {
            course.setIsActive(request.getIsActive());
        }

        course = courseRepository.save(course);
        return mapToResponse(course);
    }

    @Transactional
    public void deleteCourse(Long id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));
        courseRepository.delete(course);
    }

    @Transactional
    public CourseDTO.AssignmentResponse assignFaculty(CourseDTO.AssignmentRequest request) {
        Course course = courseRepository.findById(request.getCourseId())
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));
        
        Faculty faculty = facultyRepository.findById(request.getFacultyId())
                .orElseThrow(() -> new ResourceNotFoundException("Faculty not found"));

        CourseAssignment assignment = CourseAssignment.builder()
                .course(course)
                .faculty(faculty)
                .academicYear(request.getAcademicYear())
                .semester(request.getSemester())
                .build();

        assignment = courseAssignmentRepository.save(assignment);
        return mapToAssignmentResponse(assignment);
    }

    public List<CourseDTO.AssignmentResponse> getCourseAssignments(Long courseId) {
        return courseAssignmentRepository.findByCourseId(courseId).stream()
                .map(this::mapToAssignmentResponse)
                .collect(Collectors.toList());
    }

    public List<CourseDTO.AssignmentResponse> getFacultyAssignments(Long facultyId) {
        return courseAssignmentRepository.findByFacultyId(facultyId).stream()
                .map(this::mapToAssignmentResponse)
                .collect(Collectors.toList());
    }

    private CourseDTO.Response mapToResponse(Course course) {
        return CourseDTO.Response.builder()
                .courseId(course.getCourseId())
                .courseName(course.getCourseName())
                .courseCode(course.getCourseCode())
                .departmentId(course.getDepartment().getDepartmentId())
                .departmentName(course.getDepartment().getDepartmentName())
                .credits(course.getCredits())
                .description(course.getDescription())
                .semester(course.getSemester())
                .isActive(course.getIsActive())
                .build();
    }

    private CourseDTO.AssignmentResponse mapToAssignmentResponse(CourseAssignment assignment) {
        return CourseDTO.AssignmentResponse.builder()
                .assignmentId(assignment.getAssignmentId())
                .courseId(assignment.getCourse().getCourseId())
                .courseName(assignment.getCourse().getCourseName())
                .courseCode(assignment.getCourse().getCourseCode())
                .facultyId(assignment.getFaculty().getFacultyId())
                .facultyName(assignment.getFaculty().getFirstName() + " " + assignment.getFaculty().getLastName())
                .academicYear(assignment.getAcademicYear())
                .semester(assignment.getSemester())
                .build();
    }
}

