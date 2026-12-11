package com.university.erp.controller;

import com.university.erp.dto.AttendanceDTO;
import com.university.erp.service.AttendanceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/attendance")
@RequiredArgsConstructor
public class AttendanceController {

    private final AttendanceService attendanceService;

    @PostMapping("/mark")
    @PreAuthorize("hasAnyRole('ADMIN', 'FACULTY')")
    public ResponseEntity<AttendanceDTO.Response> markAttendance(@Valid @RequestBody AttendanceDTO.MarkRequest request) {
        return ResponseEntity.ok(attendanceService.markAttendance(request));
    }

    @PostMapping("/mark-bulk")
    @PreAuthorize("hasAnyRole('ADMIN', 'FACULTY')")
    public ResponseEntity<List<AttendanceDTO.Response>> bulkMarkAttendance(@Valid @RequestBody AttendanceDTO.BulkMarkRequest request) {
        return ResponseEntity.ok(attendanceService.bulkMarkAttendance(request));
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<AttendanceDTO.Response>> getStudentAttendance(
            @PathVariable Long studentId,
            @RequestParam String academicYear,
            @RequestParam Integer semester) {
        return ResponseEntity.ok(attendanceService.getStudentAttendance(studentId, academicYear, semester));
    }

    @GetMapping("/course/{courseId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FACULTY')")
    public ResponseEntity<List<AttendanceDTO.Response>> getCourseAttendance(
            @PathVariable Long courseId,
            @RequestParam String academicYear,
            @RequestParam Integer semester) {
        return ResponseEntity.ok(attendanceService.getCourseAttendance(courseId, academicYear, semester));
    }

    @GetMapping("/report")
    public ResponseEntity<AttendanceDTO.ReportResponse> getAttendanceReport(@RequestBody AttendanceDTO.ReportRequest request) {
        return ResponseEntity.ok(attendanceService.getAttendanceReport(request));
    }
}

