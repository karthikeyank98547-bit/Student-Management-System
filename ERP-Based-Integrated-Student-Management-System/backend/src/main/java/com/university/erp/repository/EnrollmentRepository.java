package com.university.erp.repository;

import com.university.erp.entity.Enrollment;
import com.university.erp.entity.Enrollment.EnrollmentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
    @Query("SELECT e FROM Enrollment e WHERE e.student.studentId = :studentId")
    List<Enrollment> findByStudentId(@Param("studentId") Long studentId);
    
    @Query("SELECT e FROM Enrollment e WHERE e.course.courseId = :courseId")
    List<Enrollment> findByCourseId(@Param("courseId") Long courseId);
    
    @Query("SELECT e FROM Enrollment e WHERE e.student.studentId = :studentId AND e.academicYear = :academicYear AND e.semester = :semester")
    List<Enrollment> findByStudentIdAndAcademicYearAndSemester(
        @Param("studentId") Long studentId,
        @Param("academicYear") String academicYear,
        @Param("semester") Integer semester
    );
    
    @Query("SELECT e FROM Enrollment e WHERE e.course.courseId = :courseId AND e.academicYear = :academicYear AND e.semester = :semester")
    List<Enrollment> findByCourseIdAndAcademicYearAndSemester(
        @Param("courseId") Long courseId,
        @Param("academicYear") String academicYear,
        @Param("semester") Integer semester
    );
    
    Optional<Enrollment> findByStudentIdAndCourseIdAndAcademicYearAndSemester(
        Long studentId, Long courseId, String academicYear, Integer semester
    );
    
    @Query("SELECT e FROM Enrollment e WHERE e.student.studentId = :studentId AND e.status = :status")
    List<Enrollment> findByStudentIdAndStatus(@Param("studentId") Long studentId, @Param("status") EnrollmentStatus status);
}

