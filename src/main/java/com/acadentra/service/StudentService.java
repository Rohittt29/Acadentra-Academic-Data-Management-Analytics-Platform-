package com.acadentra.service;

import com.acadentra.dto.StudentDto;
import com.acadentra.entity.Student;
import com.acadentra.repository.StudentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Page<Student> getStudents(int page, int size, String searchName, String gradeFilter) {
        Pageable pageable = PageRequest.of(page, size);
        if (gradeFilter != null && !gradeFilter.isEmpty()) {
            return studentRepository.findByGrade(gradeFilter, pageable);
        }
        if (searchName != null && !searchName.isEmpty()) {
            return studentRepository.findByNameContainingIgnoreCase(searchName, pageable);
        }
        return studentRepository.findAll(pageable);
    }

    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid student Id: " + id));
    }

    @Transactional
    public void saveStudent(StudentDto studentDto) {
        Student student = new Student();
        student.setName(studentDto.getName());
        student.setEmail(studentDto.getEmail());
        student.setEnrollmentDate(
                studentDto.getEnrollmentDate() != null ? studentDto.getEnrollmentDate() : LocalDate.now());
        studentRepository.save(student);
    }

    @Transactional
    public void updateStudent(Long id, StudentDto studentDto) {
        Student student = getStudentById(id);
        student.setName(studentDto.getName());
        student.setEmail(studentDto.getEmail());
        if (studentDto.getEnrollmentDate() != null) {
            student.setEnrollmentDate(studentDto.getEnrollmentDate());
        }
        studentRepository.save(student);
    }

    @Transactional
    public void deleteStudent(Long id) {
        Student student = getStudentById(id);
        studentRepository.delete(student);
    }
}
