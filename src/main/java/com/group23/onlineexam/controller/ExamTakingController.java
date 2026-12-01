package com.group23.onlineexam.controller;

import com.group23.onlineexam.model.Exam;
import com.group23.onlineexam.model.AnswerOption;
import com.group23.onlineexam.model.Question;
import com.group23.onlineexam.model.Result;
import com.group23.onlineexam.model.Student;

import com.group23.onlineexam.service.ExamService;
import com.group23.onlineexam.service.QuestionService;
import com.group23.onlineexam.service.ResultService;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
public class ExamTakingController {

    private final ExamService examService;
    private final QuestionService questionService;
    private final ResultService resultService;

    public ExamTakingController(
            ExamService examService,
            QuestionService questionService,
            ResultService resultService) {

        this.examService = examService;
        this.questionService = questionService;
        this.resultService = resultService;
    }

    @GetMapping("/exam/{id}")
    public String startExam(
            @PathVariable Long id,
            Model model,
            HttpSession session) {

        if (session.getAttribute("student") == null) {
            return "redirect:/register";
        }

        Exam exam = examService.getExamById(id);

        if (exam == null) {
            return "redirect:/exams";
        }

        // Fetch only questions belonging to this exam
        List<Question> questions =
                questionService.getQuestionsByExamId(id);

        if (questions.isEmpty()) {
            return "redirect:/exams";
        }

        List<Map<String, Object>> safeQuestions = new ArrayList<>();

        for (Question question : questions) {

            Map<String, Object> item = new HashMap<>();

            item.put("id", question.getId());
            item.put("questionText", question.getQuestionText());
            item.put("optionA", question.getOptionA());
            item.put("optionB", question.getOptionB());
            item.put("optionC", question.getOptionC());
            item.put("optionD", question.getOptionD());

            safeQuestions.add(item);
        }

        model.addAttribute("exam", exam);
        model.addAttribute("questions", safeQuestions);

        return "exam";
    }

    @PostMapping("/exam/{id}/submit")
    public String submitExam(
            @PathVariable Long id,
            @RequestParam Map<String, String> answers,
            Model model,
            HttpSession session) {

        Student student = (Student) session.getAttribute("student");

        if (student == null) {
            return "redirect:/register";
        }

        Exam exam = examService.getExamById(id);

        if (exam == null) {
            return "redirect:/exams";
        }

        // Fetch only questions belonging to this exam
        List<Question> questions =
                questionService.getQuestionsByExamId(id);

        if (questions.isEmpty()) {
            return "redirect:/exams";
        }

        int score = 0;
int attempted = 0;

// Array containing valid answer options
AnswerOption[] validOptions = AnswerOption.values();

for (Question question : questions) {

    String selectedAnswer =
            answers.get("q_" + question.getId());

    if (selectedAnswer == null) {
        continue;
    }

    selectedAnswer = selectedAnswer.trim().toUpperCase();

    try {

    AnswerOption selectedOption =
            AnswerOption.valueOf(selectedAnswer);

    boolean validAnswer = false;

    for (AnswerOption option : validOptions) {
        if (selectedOption == option) {
            validAnswer = true;
            break;
        }
    }

    if (!validAnswer) {
        continue;
    }

} catch (IllegalArgumentException exception) {
    continue;
}
    attempted++;

    if (selectedAnswer.equals(question.getCorrectAnswer())) {
        score++;
    }
}

        int totalQuestions = questions.size();

        double percentage = (score * 100.0) / totalQuestions;

        boolean passed = percentage >= 60;

        Result result = new Result();

        result.setStudentName(student.getName());
        result.setStudentUsn(student.getUsn());
        result.setExamName(exam.getExamName());
        result.setSubject(exam.getSubject());
        result.setScore(score);
        result.setTotalQuestions(totalQuestions);
        result.setAttempted(attempted);
        result.setPercentage(percentage);
        result.setPassed(passed);
        result.setSubmittedAt(LocalDateTime.now());

        resultService.saveResult(result);

        model.addAttribute("exam", exam);
        model.addAttribute("score", score);
        model.addAttribute("totalQuestions", totalQuestions);
        model.addAttribute("attempted", attempted);
        model.addAttribute("percentage", percentage);
        model.addAttribute("passed", passed);

        return "result";
    }
}