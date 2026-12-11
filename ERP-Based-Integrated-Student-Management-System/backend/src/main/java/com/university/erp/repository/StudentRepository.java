package com.university.erp.repository;

import com.university.erp.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    Optional<Student> findByEnrollmentNumber(String enrollmentNumber);
    Optional<Student> findByUserId(Long userId);
    boolean existsByEnrollmentNumber(String enrollmentNumber);
    
    @Query("SELECT s FROM Student s WHERE s.department.departmentId = :departmentId")
    java.util.List<Student> findByDepartmentId(@Param("departmentId") Long departmentId);
}

