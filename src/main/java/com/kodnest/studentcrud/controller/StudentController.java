package com.kodnest.studentcrud.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.kodnest.studentcrud.entity.Student;
import com.kodnest.studentcrud.service.StudentService;

@Controller
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("student", new Student());
        model.addAttribute("students", studentService.getAllStudents());
        model.addAttribute("isEdit", false);
        return "index";
    }

    @PostMapping("/students/save")
    public String saveStudent(@ModelAttribute("student") Student student, RedirectAttributes redirectAttributes) {
        if (student.getSid() != null) {
            studentService.updateStudent(student.getSid(), student);
            redirectAttributes.addFlashAttribute("message", "Student updated successfully!");
        } else {
            studentService.saveStudent(student);
            redirectAttributes.addFlashAttribute("message", "Student added successfully!");
        }
        return "redirect:/";
    }

    @GetMapping("/students/edit/{sid}")
    public String editStudent(@PathVariable("sid") Integer sid, Model model, RedirectAttributes redirectAttributes) {
        return studentService.getStudentById(sid)
                .map(student -> {
                    model.addAttribute("student", student);
                    model.addAttribute("students", studentService.getAllStudents());
                    model.addAttribute("isEdit", true);
                    return "index";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("error", "Student not found with ID: " + sid);
                    return "redirect:/";
                });
    }

    @PostMapping("/students/delete/{sid}")
    public String deleteStudent(@PathVariable("sid") Integer sid, RedirectAttributes redirectAttributes) {
        studentService.deleteStudent(sid);
        redirectAttributes.addFlashAttribute("message", "Student deleted successfully!");
        return "redirect:/";
    }
}
