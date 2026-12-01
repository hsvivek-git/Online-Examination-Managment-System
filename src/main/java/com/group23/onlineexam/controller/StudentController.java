package com.group23.onlineexam.controller;

import com.group23.onlineexam.model.Student;
import com.group23.onlineexam.service.StudentService;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/register")
    public String showRegistrationPage() {
        return "register";
    }

    @PostMapping("/register")
    public String registerStudent(
            @RequestParam String name,
            @RequestParam String usn,
            HttpSession session) {

        Student student = studentService.registerStudent(name, usn);

        session.setAttribute("student", student);

        return "redirect:/dashboard";
    }

    @GetMapping("/dashboard")
    public String showDashboard(
            HttpSession session,
            Model model) {

        Student student = (Student) session.getAttribute("student");

        if (student == null) {
            return "redirect:/register";
        }

        model.addAttribute("student", student);

        return "dashboard";
    }
}