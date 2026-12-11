package com.university.erp.service;

import com.university.erp.dto.ExamDTO;
import com.university.erp.entity.*;
import com.university.erp.exception.ResourceNotFoundException;
import com.university.erp.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ExamService {

    private final ExamRepository examRepository;
    private final CourseRepository courseRepository;

    @Transactional
    public ExamDTO.Response createExam(ExamDTO.CreateRequest request) {
        Course course = courseRepository.findById(request.getCourseId())
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));

        Exam.ExamType examType = request.getExamType() != null 
                ? Exam.ExamType.valueOf(request.getExamType().toUpperCase()) 
                : Exam.ExamType.MIDTERM;

        Exam exam = Exam.builder()
                .examName(request.getExamName())
                .course(course)
                .examDate(request.getExamDate())
                .examTime(request.getExamTime())
                .durationMinutes(request.getDurationMinutes())
                .totalMarks(request.getTotalMarks())
                .academicYear(request.getAcademicYear())
                .semester(request.getSemester())
                .examType(examType)
                .isPublished(false)
                .build();

        exam = examRepository.save(exam);
        return mapToResponse(exam);
    }

    public ExamDTO.Response getExamById(Long id) {
        Exam exam = examRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Exam not found"));
        return mapToResponse(exam);
    }

    public List<ExamDTO.Response> getAllExams() {
        return examRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<ExamDTO.Response> getExamsByCourse(Long courseId) {
        return examRepository.findByCourseId(courseId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public ExamDTO.Response updateExam(Long id, ExamDTO.UpdateRequest request) {
        Exam exam = examRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Exam not found"));

        if (request.getExamName() != null) exam.setExamName(request.getExamName());
        if (request.getExamDate() != null) exam.setExamDate(request.getExamDate());
        if (request.getExamTime() != null) exam.setExamTime(request.getExamTime());
        if (request.getDurationMinutes() != null) exam.setDurationMinutes(request.getDurationMinutes());
        if (request.getTotalMarks() != null) exam.setTotalMarks(request.getTotalMarks());
        if (request.getExamType() != null) exam.setExamType(Exam.ExamType.valueOf(request.getExamType().toUpperCase()));
        if (request.getIsPublished() != null) exam.setIsPublished(request.getIsPublished());

        exam = examRepository.save(exam);
        return mapToResponse(exam);
    }

    @Transactional
    public void deleteExam(Long id) {
        Exam exam = examRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Exam not found"));
        examRepository.delete(exam);
    }

    private ExamDTO.Response mapToResponse(Exam exam) {
        return ExamDTO.Response.builder()
                .examId(exam.getExamId())
                .examName(exam.getExamName())
                .courseId(exam.getCourse().getCourseId())
                .courseName(exam.getCourse().getCourseName())
                .courseCode(exam.getCourse().getCourseCode())
                .examDate(exam.getExamDate())
                .examTime(exam.getExamTime())
                .durationMinutes(exam.getDurationMinutes())
                .totalMarks(exam.getTotalMarks())
                .academicYear(exam.getAcademicYear())
                .semester(exam.getSemester())
                .examType(exam.getExamType().name())
                .isPublished(exam.getIsPublished())
                .build();
    }
}

