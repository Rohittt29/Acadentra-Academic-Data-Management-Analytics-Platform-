package com.acadentra.service;

import com.acadentra.entity.Enrollment;
import com.acadentra.entity.Student;
import com.acadentra.entity.Subject;
import com.acadentra.repository.EnrollmentRepository;
import com.acadentra.repository.SubjectRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class SubjectService {

    private final SubjectRepository subjectRepository;
    private final EnrollmentRepository enrollmentRepository;

    public SubjectService(SubjectRepository subjectRepository, EnrollmentRepository enrollmentRepository) {
        this.subjectRepository = subjectRepository;
        this.enrollmentRepository = enrollmentRepository;
    }

    public List<Subject> getAllSubjects() {
        return subjectRepository.findAll();
    }

    public Subject getSubjectById(Long id) {
        return subjectRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid subject Id: " + id));
    }

    @Transactional
    public void saveSubject(Subject subject) {
        subjectRepository.save(subject);
    }

    @Transactional
    public void assignSubjectToStudent(Student student, Subject subject, Integer marksObtained, Integer totalMarks) {
        Enrollment enrollment = enrollmentRepository.findByStudentAndSubject(student, subject)
                .orElse(new Enrollment(student, subject));

        enrollment.setMarksObtained(marksObtained);
        enrollment.setTotalMarks(totalMarks);

        enrollmentRepository.save(enrollment);
    }
}
