package com.group23.onlineexam.controller;

import com.group23.onlineexam.model.Exam;
import com.group23.onlineexam.service.ExamService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ExamController {

    private final ExamService examService;

    public ExamController(ExamService examService) {
        this.examService = examService;
    }

    @GetMapping("/exams")
    public String showExams(Model model) {
        model.addAttribute("exams", examService.getAllExams());
        return "exams";
    }

    @PostMapping("/admin/exams")
    public String addExam(
            @RequestParam String examName,
            @RequestParam String subject,
            @RequestParam int duration,
            @RequestParam int totalQuestions) {

        Exam exam = new Exam();
        exam.setExamName(examName);
        exam.setSubject(subject);
        exam.setDuration(duration);
        exam.setTotalQuestions(totalQuestions);

        examService.addExam(exam);

        return "redirect:/exams";
    }
}