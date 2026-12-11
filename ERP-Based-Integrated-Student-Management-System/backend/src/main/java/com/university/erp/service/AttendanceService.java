package com.university.erp.service;

import com.university.erp.entity.Attendance;
import com.university.erp.entity.Attendance.AttendanceStatus;
import com.university.erp.repository.AttendanceRepository;
import com.university.erp.repository.StudentRepository;
import com.university.erp.repository.CourseRepository;
import com.university.erp.repository.FacultyRepository;
import com.university.erp.dto.AttendanceDTO.MarkRequest;
import com.university.erp.dto.AttendanceDTO.BulkMarkRequest;
import com.university.erp.dto.AttendanceDTO.ReportRequest;
import com.university.erp.dto.AttendanceDTO.Response;
import com.university.erp.dto.AttendanceDTO.StudentAttendance;
import com.university.erp.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AttendanceService {

    private final AttendanceRepository attendanceRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final FacultyRepository facultyRepository;

    @Transactional
    public Response markAttendance(MarkRequest request) {
        var student = studentRepository.findById(request.getStudentId())
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));
        
        var course = courseRepository.findById(request.getCourseId())
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));
        
        var faculty = facultyRepository.findById(request.getFacultyId())
                .orElseThrow(() -> new ResourceNotFoundException("Faculty not found"));

        Attendance attendance = Attendance.builder()
                .student(student)
                .course(course)
                .faculty(faculty)
                .attendanceDate(request.getAttendanceDate())
                .status(AttendanceStatus.valueOf(request.getStatus()))
                .academicYear(request.getAcademicYear())
                .semester(request.getSemester())
                .build();

        attendance = attendanceRepository.save(attendance);
        
        return mapToResponse(attendance);
    }

    @Transactional
    public List<Response> bulkMarkAttendance(BulkMarkRequest request) {
        var course = courseRepository.findById(request.getCourseId())
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));
        
        var faculty = facultyRepository.findById(request.getFacultyId())
                .orElseThrow(() -> new ResourceNotFoundException("Faculty not found"));

        List<Response> responses = new ArrayList<>();
        
        for (BulkMarkRequest.BulkMarkItem item : request.getAttendanceList()) {
            var student = studentRepository.findById(item.getStudentId())
                    .orElseThrow(() -> new ResourceNotFoundException("Student not found: " + item.getStudentId()));

            Attendance attendance = Attendance.builder()
                    .student(student)
                    .course(course)
                    .faculty(faculty)
                    .attendanceDate(request.getAttendanceDate())
                    .status(AttendanceStatus.valueOf(item.getStatus()))
                    .academicYear(request.getAcademicYear())
                    .semester(request.getSemester())
                    .build();

            attendance = attendanceRepository.save(attendance);
            responses.add(mapToResponse(attendance));
        }
        
        return responses;
    }

    public List<StudentAttendance> getStudentAttendance(ReportRequest request) {
        List<Attendance> attendances = attendanceRepository
                .findByStudentStudentIdAndAcademicYearAndSemester(
                        request.getStudentId(), 
                        request.getAcademicYear(), 
                        request.getSemester());

        return attendances.stream()
                .map(this::mapToStudentAttendance)
                .collect(Collectors.toList());
    }

    public List<Attendance> getCourseAttendance(Long courseId, String academicYear, Integer semester) {
        return attendanceRepository.findByCourseCourseIdAndAcademicYearAndSemester(
                courseId, academicYear, semester);
    }

    private Response mapToResponse(Attendance attendance) {
        return Response.builder()
                .attendanceId(attendance.getAttendanceId())
                .studentId(attendance.getStudent().getStudentId())
                .studentName(attendance.getStudent().getFirstName() + " " + attendance.getStudent().getLastName())
                .courseId(attendance.getCourse().getCourseId())
                .courseName(attendance.getCourse().getCourseName())
                .facultyId(attendance.getFaculty().getFacultyId())
                .facultyName(attendance.getFaculty().getFirstName() + " " + attendance.getFaculty().getLastName())
                .attendanceDate(attendance.getAttendanceDate())
                .status(attendance.getStatus().name())
                .academicYear(attendance.getAcademicYear())
                .semester(attendance.getSemester())
                .build();
    }

    private StudentAttendance mapToStudentAttendance(Attendance attendance) {
        return StudentAttendance.builder()
                .attendanceId(attendance.getAttendanceId())
                .courseName(attendance.getCourse().getCourseName())
                .courseCode(attendance.getCourse().getCourseCode())
                .attendanceDate(attendance.getAttendanceDate())
                .status(attendance.getStatus().name())
                .build();
    }
}

