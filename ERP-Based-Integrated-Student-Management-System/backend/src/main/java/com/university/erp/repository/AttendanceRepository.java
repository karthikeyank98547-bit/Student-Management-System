package com.university.erp.repository;

import com.university.erp.entity.Attendance;
import com.university.erp.entity.Attendance.AttendanceStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface AttendanceRepository extends JpaRepository<Attendance, Long> {
    @Query("SELECT a FROM Attendance a WHERE a.student.studentId = :studentId")
    List<Attendance> findByStudentId(@Param("studentId") Long studentId);
    
    @Query("SELECT a FROM Attendance a WHERE a.course.courseId = :courseId")
    List<Attendance> findByCourseId(@Param("courseId") Long courseId);
    
    @Query("SELECT a FROM Attendance a WHERE a.faculty.facultyId = :facultyId")
    List<Attendance> findByFacultyId(@Param("facultyId") Long facultyId);
    
    @Query("SELECT a FROM Attendance a WHERE a.student.studentId = :studentId AND a.course.courseId = :courseId AND a.academicYear = :academicYear AND a.semester = :semester")
    List<Attendance> findByStudentIdAndCourseIdAndAcademicYearAndSemester(
        @Param("studentId") Long studentId,
        @Param("courseId") Long courseId,
        @Param("academicYear") String academicYear,
        @Param("semester") Integer semester
    );
    
    @Query("SELECT a FROM Attendance a WHERE a.course.courseId = :courseId AND a.attendanceDate = :attendanceDate")
    List<Attendance> findByCourseIdAndAttendanceDate(
        @Param("courseId") Long courseId,
        @Param("attendanceDate") LocalDate attendanceDate
    );
    
    @Query("SELECT COUNT(a) FROM Attendance a WHERE a.student.studentId = :studentId AND a.status = :status")
    Long countByStudentIdAndStatus(@Param("studentId") Long studentId, @Param("status") AttendanceStatus status);
    
    @Query("SELECT COUNT(a) FROM Attendance a WHERE a.student.studentId = :studentId AND a.course.courseId = :courseId AND a.academicYear = :academicYear AND a.semester = :semester")
    Long countByStudentIdAndCourseIdAndAcademicYearAndSemester(
        @Param("studentId") Long studentId,
        @Param("courseId") Long courseId,
        @Param("academicYear") String academicYear,
        @Param("semester") Integer semester
    );
}

