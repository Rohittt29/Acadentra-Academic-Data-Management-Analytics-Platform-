package com.acadentra.controller;

import com.acadentra.entity.Subject;
import com.acadentra.service.SubjectService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/subjects")
public class SubjectController {

    private final SubjectService subjectService;

    public SubjectController(SubjectService subjectService) {
        this.subjectService = subjectService;
    }

    @GetMapping
    public String listSubjects(Model model) {
        model.addAttribute("subjects", subjectService.getAllSubjects());
        return "subjects/list";
    }

    @GetMapping("/add")
    public String showAddSubjectForm(Model model) {
        model.addAttribute("subject", new Subject());
        return "subjects/add-subject";
    }

    @PostMapping("/add")
    public String addSubject(@Valid @ModelAttribute("subject") Subject subject,
            BindingResult result, RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "subjects/add-subject";
        }

        try {
            subjectService.saveSubject(subject);
            redirectAttributes.addFlashAttribute("successMessage", "Subject added successfully!");
        } catch (Exception e) {
            result.rejectValue("code", "error.subject", "Subject code may already exist.");
            return "subjects/add-subject";
        }

        return "redirect:/subjects";
    }
}
