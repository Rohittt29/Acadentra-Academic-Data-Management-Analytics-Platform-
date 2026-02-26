package com.acadentra.service;

import com.acadentra.dto.DashboardSummary;
import com.acadentra.entity.Student;
import com.acadentra.repository.EnrollmentRepository;
import com.acadentra.repository.StudentRepository;
import com.acadentra.repository.SubjectRepository;
import org.springframework.stereotype.Service;

@Service
public class DashboardService {

    private final StudentRepository studentRepository;
    private final SubjectRepository subjectRepository;
    private final EnrollmentRepository enrollmentRepository;

    public DashboardService(StudentRepository studentRepository, SubjectRepository subjectRepository,
            EnrollmentRepository enrollmentRepository) {
        this.studentRepository = studentRepository;
        this.subjectRepository = subjectRepository;
        this.enrollmentRepository = enrollmentRepository;
    }

    public DashboardSummary getSummary() {
        long totalStudents = studentRepository.count();
        long totalSubjects = subjectRepository.count();
        Double averagePerformance = enrollmentRepository.getOverallAveragePerformance();

        Long topStudentId = enrollmentRepository.getTopStudentId();
        String topStudentName = "N/A";
        if (topStudentId != null) {
            topStudentName = studentRepository.findById(topStudentId).map(Student::getName).orElse("N/A");
        }

        return new DashboardSummary(
                totalStudents,
                totalSubjects,
                averagePerformance != null ? averagePerformance : 0.0,
                topStudentName);
    }
}
