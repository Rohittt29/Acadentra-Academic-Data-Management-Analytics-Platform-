package com.acadentra.repository;

import com.acadentra.entity.Enrollment;
import com.acadentra.entity.Student;
import com.acadentra.entity.Subject;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
    Optional<Enrollment> findByStudentAndSubject(Student student, Subject subject);

    @Query("SELECT AVG( (e.marksObtained * 1.0) / e.totalMarks * 100 ) FROM Enrollment e WHERE e.marksObtained IS NOT NULL AND e.totalMarks > 0")
    Double getOverallAveragePerformance();

    // Find highest average student ID
    @Query(value = "SELECT student_id FROM enrollments WHERE marks_obtained IS NOT NULL AND total_marks > 0 GROUP BY student_id ORDER BY AVG((marks_obtained * 1.0) / total_marks * 100) DESC LIMIT 1", nativeQuery = true)
    Long getTopStudentId();
}
