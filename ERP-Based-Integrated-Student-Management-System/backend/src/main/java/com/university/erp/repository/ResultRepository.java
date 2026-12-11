package com.university.erp.repository;

import com.university.erp.entity.Result;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ResultRepository extends JpaRepository<Result, Long> {
    @Query("SELECT r FROM Result r WHERE r.student.studentId = :studentId")
    List<Result> findByStudentId(@Param("studentId") Long studentId);
    
    @Query("SELECT r FROM Result r WHERE r.exam.examId = :examId")
    List<Result> findByExamId(@Param("examId") Long examId);
    
    @Query("SELECT r FROM Result r WHERE r.student.studentId = :studentId AND r.exam.exam.courseId = :courseId")
    List<Result> findByStudentIdAndCourseId(@Param("studentId") Long studentId, @Param("courseId") Long courseId);
    
    Optional<Result> findByStudentIdAndExamId(Long studentId, Long examId);
    
    @Query("SELECT r FROM Result r WHERE r.exam.examId = :examId AND r.exam.isPublished = true")
    List<Result> findByExamIdAndPublished(@Param("examId") Long examId);
}

