package com.university.erp.repository;

import com.university.erp.entity.Exam;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ExamRepository extends JpaRepository<Exam, Long> {
    @Query("SELECT e FROM Exam e WHERE e.course.courseId = :courseId")
    List<Exam> findByCourseId(@Param("courseId") Long courseId);
    
    @Query("SELECT e FROM Exam e WHERE e.course.courseId = :courseId AND e.academicYear = :academicYear AND e.semester = :semester")
    List<Exam> findByCourseIdAndAcademicYearAndSemester(
        @Param("courseId") Long courseId,
        @Param("academicYear") String academicYear,
        @Param("semester") Integer semester
    );
    
    @Query("SELECT e FROM Exam e WHERE e.examDate >= :startDate AND e.examDate <= :endDate")
    List<Exam> findByExamDateBetween(LocalDate startDate, LocalDate endDate);
    
    @Query("SELECT e FROM Exam e WHERE e.isPublished = :isPublished")
    List<Exam> findByIsPublished(@Param("isPublished") Boolean isPublished);
}

