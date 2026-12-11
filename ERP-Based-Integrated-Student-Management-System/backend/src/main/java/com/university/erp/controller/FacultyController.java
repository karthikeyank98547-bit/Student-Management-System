package com.university.erp.controller;

import com.university.erp.dto.FacultyDTO;
import com.university.erp.service.FacultyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/faculty")
@RequiredArgsConstructor
public class FacultyController {

    private final FacultyService facultyService;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<FacultyDTO.Response> createFaculty(@Valid @RequestBody FacultyDTO.CreateRequest request) {
        return ResponseEntity.ok(facultyService.createFaculty(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<FacultyDTO.Response> getFacultyById(@PathVariable Long id) {
        return ResponseEntity.ok(facultyService.getFacultyById(id));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<FacultyDTO.Response> getFacultyByUserId(@PathVariable Long userId) {
        return ResponseEntity.ok(facultyService.getFacultyByUserId(userId));
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'FACULTY')")
    public ResponseEntity<List<FacultyDTO.Response>> getAllFaculty() {
        return ResponseEntity.ok(facultyService.getAllFaculty());
    }

    @GetMapping("/department/{departmentId}")
    public ResponseEntity<List<FacultyDTO.Response>> getFacultyByDepartment(@PathVariable Long departmentId) {
        return ResponseEntity.ok(facultyService.getFacultyByDepartment(departmentId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<FacultyDTO.Response> updateFaculty(@PathVariable Long id, @RequestBody FacultyDTO.UpdateRequest request) {
        return ResponseEntity.ok(facultyService.updateFaculty(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteFaculty(@PathVariable Long id) {
        facultyService.deleteFaculty(id);
        return ResponseEntity.ok().build();
    }
}

