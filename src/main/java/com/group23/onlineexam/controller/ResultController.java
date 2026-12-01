package com.group23.onlineexam.controller;

import com.group23.onlineexam.model.Student;
import com.group23.onlineexam.service.ResultService;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ResultController {

    private final ResultService resultService;

    public ResultController(ResultService resultService) {
        this.resultService = resultService;
    }

    @GetMapping("/results")
    public String showResults(Model model, HttpSession session) {

        Student student = (Student) session.getAttribute("student");

        if (student == null) {
            return "redirect:/register";
        }

        model.addAttribute("student", student);

        model.addAttribute(
                "results",
                resultService.getResultsByStudent(student.getUsn())
        );

        return "results";
    }
}