package com.university.erp.repository;

import com.university.erp.entity.CourseAssignment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CourseAssignmentRepository extends JpaRepository<CourseAssignment, Long> {
    @Query("SELECT ca FROM CourseAssignment ca WHERE ca.faculty.facultyId = :facultyId")
    List<CourseAssignment> findByFacultyId(@Param("facultyId") Long facultyId);
    
    @Query("SELECT ca FROM CourseAssignment ca WHERE ca.course.courseId = :courseId")
    List<CourseAssignment> findByCourseId(@Param("courseId") Long courseId);
    
    @Query("SELECT ca FROM CourseAssignment ca WHERE ca.faculty.facultyId = :facultyId AND ca.academicYear = :academicYear AND ca.semester = :semester")
    List<CourseAssignment> findByFacultyIdAndAcademicYearAndSemester(
        @Param("facultyId") Long facultyId,
        @Param("academicYear") String academicYear,
        @Param("semester") Integer semester
    );
    
    Optional<CourseAssignment> findByCourseIdAndAcademicYearAndSemester(Long courseId, String academicYear, Integer semester);
}

