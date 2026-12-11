package com.university.erp.repository;

import com.university.erp.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {
    @Query("SELECT n FROM Notification n WHERE n.targetRole.roleId = :roleId ORDER BY n.createdAt DESC")
    List<Notification> findByTargetRoleId(@Param("roleId") Long roleId);
    
    @Query("SELECT n FROM Notification n WHERE n.targetStudent.studentId = :studentId ORDER BY n.createdAt DESC")
    List<Notification> findByTargetStudentId(@Param("studentId") Long studentId);
    
    @Query("SELECT n FROM Notification n WHERE n.targetFaculty.facultyId = :facultyId ORDER BY n.createdAt DESC")
    List<Notification> findByTargetFacultyId(@Param("facultyId") Long facultyId);
    
    @Query("SELECT n FROM Notification n WHERE n.sender.userId = :senderId ORDER BY n.createdAt DESC")
    List<Notification> findBySenderId(@Param("senderId") Long senderId);
    
    @Query("SELECT n FROM Notification n WHERE (n.targetRole.roleId = :roleId OR n.targetRole IS NULL) AND n.isRead = false ORDER BY n.createdAt DESC")
    List<Notification> findUnreadByTargetRoleId(@Param("roleId") Long roleId);
}

