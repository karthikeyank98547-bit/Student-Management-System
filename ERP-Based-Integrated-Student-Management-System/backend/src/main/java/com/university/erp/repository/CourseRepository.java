package com.university.erp.repository;

import com.university.erp.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    Optional<Course> findByCourseCode(String courseCode);
    boolean existsByCourseCode(String courseCode);
    
    @Query("SELECT c FROM Course c WHERE c.department.departmentId = :departmentId")
    List<Course> findByDepartmentId(@Param("departmentId") Long departmentId);
    
    @Query("SELECT c FROM Course c WHERE c.semester = :semester AND c.department.departmentId = :departmentId")
    List<Course> findBySemesterAndDepartmentId(@Param("semester") Integer semester, @Param("departmentId") Long departmentId);
}

