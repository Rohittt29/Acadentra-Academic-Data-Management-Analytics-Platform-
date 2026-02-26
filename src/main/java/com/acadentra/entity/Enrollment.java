package com.acadentra.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "enrollments", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"student_id", "subject_id"})
})
public class Enrollment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "subject_id", nullable = false)
    private Subject subject;

    private Integer marksObtained;
    private Integer totalMarks;

    private String grade;

    public Enrollment() {
    }

    public Enrollment(Student student, Subject subject) {
        this.student = student;
        this.subject = subject;
    }

    // Auto-calculate grade based on marks
    public void calculateGrade() {
        if (marksObtained == null || totalMarks == null || totalMarks == 0) {
            this.grade = "N/A";
            return;
        }
        
        double percentage = ((double) marksObtained / totalMarks) * 100;
        if (percentage >= 90) this.grade = "A+";
        else if (percentage >= 80) this.grade = "A";
        else if (percentage >= 70) this.grade = "B+";
        else if (percentage >= 60) this.grade = "B";
        else if (percentage >= 50) this.grade = "C";
        else if (percentage >= 40) this.grade = "D";
        else this.grade = "F";
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }

    public Subject getSubject() { return subject; }
    public void setSubject(Subject subject) { this.subject = subject; }

    public Integer getMarksObtained() { return marksObtained; }
    public void setMarksObtained(Integer marksObtained) { 
        this.marksObtained = marksObtained; 
        calculateGrade();
    }

    public Integer getTotalMarks() { return totalMarks; }
    public void setTotalMarks(Integer totalMarks) { 
        this.totalMarks = totalMarks; 
        calculateGrade();
    }

    public String getGrade() { return grade; }
    public void setGrade(String grade) { this.grade = grade; }
}
