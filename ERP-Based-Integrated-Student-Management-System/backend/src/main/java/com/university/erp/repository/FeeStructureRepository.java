package com.university.erp.repository;

import com.university.erp.entity.FeeStructure;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FeeStructureRepository extends JpaRepository<FeeStructure, Long> {
    @Query("SELECT fs FROM FeeStructure fs WHERE fs.department.departmentId = :departmentId")
    List<FeeStructure> findByDepartmentId(@Param("departmentId") Long departmentId);
    
    Optional<FeeStructure> findByDepartmentIdAndAcademicYearAndSemester(
        Long departmentId, String academicYear, Integer semester
    );
}

