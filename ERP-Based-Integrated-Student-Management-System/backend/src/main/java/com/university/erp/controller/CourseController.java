package com.university.erp.controller;

import com.university.erp.dto.CourseDTO;
import com.university.erp.service.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<CourseDTO.Response> createCourse(@Valid @RequestBody CourseDTO.CreateRequest request) {
        return ResponseEntity.ok(courseService.createCourse(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CourseDTO.Response> getCourseById(@PathVariable Long id) {
        return ResponseEntity.ok(courseService.getCourseById(id));
    }

    @GetMapping
    public ResponseEntity<List<CourseDTO.Response>> getAllCourses() {
        return ResponseEntity.ok(courseService.getAllCourses());
    }

    @GetMapping("/department/{departmentId}")
    public ResponseEntity<List<CourseDTO.Response>> getCoursesByDepartment(@PathVariable Long departmentId) {
        return ResponseEntity.ok(courseService.getCoursesByDepartment(departmentId));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<CourseDTO.Response> updateCourse(@PathVariable Long id, @RequestBody CourseDTO.UpdateRequest request) {
        return ResponseEntity.ok(courseService.updateCourse(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteCourse(@PathVariable Long id) {
        courseService.deleteCourse(id);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/assign")
    @PreAuthorize("hasAnyRole('ADMIN', 'FACULTY')")
    public ResponseEntity<CourseDTO.AssignmentResponse> assignFaculty(@Valid @RequestBody CourseDTO.AssignmentRequest request) {
        return ResponseEntity.ok(courseService.assignFaculty(request));
    }

    @GetMapping("/{courseId}/assignments")
    public ResponseEntity<List<CourseDTO.AssignmentResponse>> getCourseAssignments(@PathVariable Long courseId) {
        return ResponseEntity.ok(courseService.getCourseAssignments(courseId));
    }

    @GetMapping("/faculty/{facultyId}/assignments")
    public ResponseEntity<List<CourseDTO.AssignmentResponse>> getFacultyAssignments(@PathVariable Long facultyId) {
        return ResponseEntity.ok(courseService.getFacultyAssignments(facultyId));
    }
}

