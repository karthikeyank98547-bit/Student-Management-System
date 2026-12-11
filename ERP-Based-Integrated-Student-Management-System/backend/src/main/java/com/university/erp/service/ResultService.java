package com.university.erp.service;

import com.university.erp.dto.ResultDTO;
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
public class ResultService {

    private final ResultRepository resultRepository;
    private final StudentRepository studentRepository;
    private final ExamRepository examRepository;

    @Transactional
    public ResultDTO.Response createResult(ResultDTO.CreateRequest request) {
        Student student = studentRepository.findById(request.getStudentId())
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));
        
        Exam exam = examRepository.findById(request.getExamId())
                .orElseThrow(() -> new ResourceNotFoundException("Exam not found"));

        Result result = Result.builder()
                .student(student)
                .exam(exam)
                .marksObtained(request.getMarksObtained())
                .grade(calculateGrade(request.getMarksObtained(), exam.getTotalMarks()))
                .remarks(request.getRemarks())
                .build();

        result = resultRepository.save(result);
        return mapToResponse(result);
    }

    public ResultDTO.Response getResultById(Long id) {
        Result result = resultRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Result not found"));
        return mapToResponse(result);
    }

    public List<ResultDTO.Response> getResultsByStudent(Long studentId) {
        return resultRepository.findByStudentId(studentId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<ResultDTO.Response> getResultsByExam(Long examId) {
        return resultRepository.findByExamId(examId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public ResultDTO.Response updateResult(Long id, ResultDTO.UpdateRequest request) {
        Result result = resultRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Result not found"));

        if (request.getMarksObtained() != null) {
            result.setMarksObtained(request.getMarksObtained());
            result.setGrade(calculateGrade(request.getMarksObtained(), result.getExam().getTotalMarks()));
        }
        if (request.getGrade() != null) result.setGrade(request.getGrade());
        if (request.getRemarks() != null) result.setRemarks(request.getRemarks());

        result = resultRepository.save(result);
        return mapToResponse(result);
    }

    @Transactional
    public void deleteResult(Long id) {
        Result result = resultRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Result not found"));
        resultRepository.delete(result);
    }

    private String calculateGrade(java.math.BigDecimal marks, Integer totalMarks) {
        double percentage = marks.doubleValue() * 100 / totalMarks;
        if (percentage >= 90) return "A+";
        if (percentage >= 80) return "A";
        if (percentage >= 70) return "B+";
        if (percentage >= 60) return "B";
        if (percentage >= 50) return "C";
        if (percentage >= 40) return "D";
        return "F";
    }

    private ResultDTO.Response mapToResponse(Result result) {
        return ResultDTO.Response.builder()
                .resultId(result.getResultId())
                .studentId(result.getStudent().getStudentId())
                .studentName(result.getStudent().getFirstName() + " " + result.getStudent().getLastName())
                .enrollmentNumber(result.getStudent().getEnrollmentNumber())
                .examId(result.getExam().getExamId())
                .examName(result.getExam().getExamName())
                .courseId(result.getExam().getCourse().getCourseId())
                .courseName(result.getExam().getCourse().getCourseName())
                .marksObtained(result.getMarksObtained())
                .totalMarks(result.getExam().getTotalMarks())
                .grade(result.getGrade())
                .remarks(result.getRemarks())
                .build();
    }
}

