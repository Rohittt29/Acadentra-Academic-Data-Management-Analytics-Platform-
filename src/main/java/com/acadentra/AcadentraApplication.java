package com.acadentra;

import com.acadentra.entity.Student;
import com.acadentra.entity.Subject;
import com.acadentra.repository.StudentRepository;
import com.acadentra.repository.SubjectRepository;
import com.acadentra.service.SubjectService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;

import org.springframework.context.annotation.Profile;

@SpringBootApplication
public class AcadentraApplication {

	public static void main(String[] args) {
		SpringApplication.run(AcadentraApplication.class, args);
	}

	@Bean
	@Profile("!test")
	public CommandLineRunner loadData(StudentRepository studentRepository,
			SubjectRepository subjectRepository,
			SubjectService subjectService) {
		return (args) -> {
			if (studentRepository.count() == 0 && subjectRepository.count() == 0) {
				// Seed Subjects
				Subject sub1 = new Subject("Computer Science 101", "CS101");
				Subject sub2 = new Subject("Data Structures", "CS201");
				Subject sub3 = new Subject("Algorithms", "CS301");
				subjectRepository.save(sub1);
				subjectRepository.save(sub2);
				subjectRepository.save(sub3);

				// Seed Students
				Student stu1 = new Student("Alice Johnson", "alice@example.com", LocalDate.of(2023, 8, 1));
				Student stu2 = new Student("Bob Smith", "bob@example.com", LocalDate.of(2023, 8, 2));
				Student stu3 = new Student("Charlie Brown", "charlie@example.com", LocalDate.of(2023, 8, 3));

				studentRepository.save(stu1);
				studentRepository.save(stu2);
				studentRepository.save(stu3);

				// Assign Marks
				subjectService.assignSubjectToStudent(stu1, sub1, 95, 100);
				subjectService.assignSubjectToStudent(stu1, sub2, 88, 100);

				subjectService.assignSubjectToStudent(stu2, sub1, 75, 100);
				subjectService.assignSubjectToStudent(stu2, sub2, 60, 100);

				subjectService.assignSubjectToStudent(stu3, sub3, 92, 100);
			}
		};
	}
}
