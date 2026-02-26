package com.acadentra.controller;

import com.acadentra.dto.EnrollmentForm;
import com.acadentra.dto.StudentDto;
import com.acadentra.entity.Student;
import com.acadentra.service.StudentService;
import com.acadentra.service.SubjectService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;
    private final SubjectService subjectService;

    public StudentController(StudentService studentService, SubjectService subjectService) {
        this.studentService = studentService;
        this.subjectService = subjectService;
    }

    @GetMapping
    public String listStudents(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String grade,
            Model model) {

        Page<Student> studentPage = studentService.getStudents(page, size, search, grade);

        model.addAttribute("students", studentPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", studentPage.getTotalPages());
        model.addAttribute("search", search);
        model.addAttribute("grade", grade);

        return "students/list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("studentDto", new StudentDto());
        return "students/add-student";
    }

    @PostMapping("/add")
    public String addStudent(@Valid @ModelAttribute("studentDto") StudentDto studentDto,
            BindingResult result, RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "students/add-student";
        }
        try {
            studentService.saveStudent(studentDto);
            redirectAttributes.addFlashAttribute("successMessage", "Student added successfully!");
        } catch (Exception e) {
            result.rejectValue("email", "error.studentDto", "Email must be unique.");
            return "students/add-student";
        }
        return "redirect:/students";
    }

    @GetMapping("/{id}")
    public String viewStudent(@PathVariable Long id, Model model) {
        model.addAttribute("student", studentService.getStudentById(id));
        return "students/view-student";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Student student = studentService.getStudentById(id);
        StudentDto dto = new StudentDto();
        dto.setId(student.getId());
        dto.setName(student.getName());
        dto.setEmail(student.getEmail());
        dto.setEnrollmentDate(student.getEnrollmentDate());

        model.addAttribute("studentDto", dto);
        return "students/edit-student";
    }

    @PostMapping("/edit/{id}")
    public String editStudent(@PathVariable Long id, @Valid @ModelAttribute("studentDto") StudentDto studentDto,
            BindingResult result, RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "students/edit-student";
        }
        try {
            studentService.updateStudent(id, studentDto);
            redirectAttributes.addFlashAttribute("successMessage", "Student updated successfully!");
        } catch (Exception e) {
            result.rejectValue("email", "error.studentDto", "Ensure email is unique.");
            return "students/edit-student";
        }
        return "redirect:/students";
    }

    @PostMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        studentService.deleteStudent(id);
        redirectAttributes.addFlashAttribute("successMessage", "Student deleted successfully!");
        return "redirect:/students";
    }

    @GetMapping("/{id}/marks/add")
    public String showAddMarksForm(@PathVariable Long id, Model model) {
        model.addAttribute("student", studentService.getStudentById(id));
        model.addAttribute("subjects", subjectService.getAllSubjects());
        model.addAttribute("enrollmentForm", new EnrollmentForm());
        return "students/add-marks";
    }

    @PostMapping("/{id}/marks/add")
    public String addMarks(@PathVariable Long id,
            @Valid @ModelAttribute("enrollmentForm") EnrollmentForm form,
            BindingResult result, Model model, RedirectAttributes redirectAttributes) {
        Student student = studentService.getStudentById(id);
        if (result.hasErrors()) {
            model.addAttribute("student", student);
            model.addAttribute("subjects", subjectService.getAllSubjects());
            return "students/add-marks";
        }

        subjectService.assignSubjectToStudent(
                student,
                subjectService.getSubjectById(form.getSubjectId()),
                form.getMarksObtained(),
                form.getTotalMarks());

        redirectAttributes.addFlashAttribute("successMessage", "Marks added successfully!");
        return "redirect:/students/" + id;
    }
}
