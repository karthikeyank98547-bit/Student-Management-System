package com.university.erp.repository;

import com.university.erp.entity.Faculty;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.List;

@Repository
public interface FacultyRepository extends JpaRepository<Faculty, Long> {
    Optional<Faculty> findByEmployeeId(String employeeId);
    Optional<Faculty> findByUserId(Long userId);
    boolean existsByEmployeeId(String employeeId);
    
    @Query("SELECT f FROM Faculty f WHERE f.department.departmentId = :departmentId")
    List<Faculty> findByDepartmentId(@Param("departmentId") Long departmentId);
}

