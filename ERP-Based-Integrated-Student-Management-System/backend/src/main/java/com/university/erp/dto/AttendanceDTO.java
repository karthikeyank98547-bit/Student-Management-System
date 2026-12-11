package com.university.erp.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

public class AttendanceDTO {

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class MarkRequest {
        private Long studentId;
        private Long courseId;
        private Long facultyId;
        private LocalDate attendanceDate;
        private String status;
        private String academicYear;
        private Integer semester;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class BulkMarkRequest {
        private Long courseId;
        private Long facultyId;
        private LocalDate attendanceDate;
        private String academicYear;
        private Integer semester;
        private List<BulkMarkItem> attendanceList;

        @Data
        @NoArgsConstructor
        @AllArgsConstructor
        @Builder
        public static class BulkMarkItem {
            private Long studentId;
            private String status;
        }
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class ReportRequest {
        private Long studentId;
        private String academicYear;
        private Integer semester;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Response {
        private Long attendanceId;
        private Long studentId;
        private String studentName;
        private Long courseId;
        private String courseName;
        private Long facultyId;
        private String facultyName;
        private LocalDate attendanceDate;
        private String status;
        private String academicYear;
        private Integer semester;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class StudentAttendance {
        private Long attendanceId;
        private String courseName;
        private String courseCode;
        private LocalDate attendanceDate;
        private String status;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class ReportResponse {
        private Long studentId;
        private String studentName;
        private String enrollmentNumber;
        private List<StudentAttendance> attendanceList;
        private Long totalDays;
        private Long presentDays;
        private Long absentDays;
        private Long leaveDays;
        private Double attendancePercentage;
    }
}

