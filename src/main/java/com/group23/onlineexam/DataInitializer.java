package com.group23.onlineexam;

import com.group23.onlineexam.model.Exam;
import com.group23.onlineexam.model.Question;
import com.group23.onlineexam.repository.ExamRepository;
import com.group23.onlineexam.repository.QuestionRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner loadDemoData(
            ExamRepository examRepository,
            QuestionRepository questionRepository) {

        return args -> {

            // Find or create Java examination
            Exam javaExam = examRepository.findAll()
                    .stream()
                    .filter(e -> e.getExamName()
                            .equals("Java Fundamentals"))
                    .findFirst()
                    .orElseGet(() -> {
                        Exam exam = new Exam();
                        exam.setExamName("Java Fundamentals");
                        exam.setSubject("Java Programming");
                        exam.setDuration(10);
                        exam.setTotalQuestions(5);
                        return examRepository.save(exam);
                    });

            // Attach existing Java questions to Java examination
            List<Question> allQuestions = questionRepository.findAll();

            for (Question question : allQuestions) {
                if (question.getExam() == null) {
                    question.setExam(javaExam);
                    questionRepository.save(question);
                }
            }

            // Add Java questions if none exist
            if (questionRepository.findByExamId(javaExam.getId()).isEmpty()) {

                addQuestion(questionRepository, javaExam,
                        "What does JVM stand for?",
                        "Java Variable Method",
                        "Java Virtual Machine",
                        "Java Visual Model",
                        "Java Verified Machine", "B");

                addQuestion(questionRepository, javaExam,
                        "Which keyword is used to inherit a class in Java?",
                        "implements", "import", "extends", "inherits", "C");

                addQuestion(questionRepository, javaExam,
                        "Which data type stores true or false values in Java?",
                        "int", "String", "char", "boolean", "D");

                addQuestion(questionRepository, javaExam,
                        "Which method is the entry point of a standard Java application?",
                        "start()", "main()", "run()", "execute()", "B");

                addQuestion(questionRepository, javaExam,
                        "Which keyword is used to begin an exception-handling block in Java?",
                        "try", "throw", "final", "static", "A");
            }

            // Find or create DSA examination
            Exam dsaExam = examRepository.findAll()
                    .stream()
                    .filter(e -> e.getExamName()
                            .equals("Data Structures and Algorithms"))
                    .findFirst()
                    .orElseGet(() -> {
                        Exam exam = new Exam();
                        exam.setExamName("Data Structures and Algorithms");
                        exam.setSubject("Data Structures and Algorithms");
                        exam.setDuration(10);
                        exam.setTotalQuestions(5);
                        return examRepository.save(exam);
                    });

            // Add DSA questions only if they do not already exist
            if (questionRepository.findByExamId(dsaExam.getId()).isEmpty()) {

                // Question 1 - calloc
                addQuestion(questionRepository, dsaExam,
                        "Which of the following C functions is used for allocating memory for multiple elements?",
                        "malloc()", "calloc()", "realloc()", "free()", "B");

                // Question 2 - Stack
                addQuestion(questionRepository, dsaExam,
                        "Which principle does a stack follow?",
                        "FIFO", "LIFO", "FILO only", "None of the above", "B");

                // Question 3 - Queue
                addQuestion(questionRepository, dsaExam,
                        "In a queue, insertion of elements is performed at which end?",
                        "Front end", "Rear end", "Both A and B",
                        "None of the above", "B");

                // Question 4 - Linked List
                addQuestion(questionRepository, dsaExam,
                        "Which of the following is a basic component of a linked list?",
                        "Node", "Pointer", "Both A and B",
                        "None of the above", "C");

                // Question 5 - Sparse Matrix
                addQuestion(questionRepository, dsaExam,
                        "What is a sparse matrix?",
                        "A matrix containing a large number of zero elements",
                        "A matrix containing a large number of non-zero elements",
                        "Both A and B", "None of the above", "A");
            }

            System.out.println("==================================");
            System.out.println("EXAMINATION DATA INITIALIZED!");
            System.out.println("Java Fundamentals: 5 Questions");
            System.out.println("DSA: 5 Questions");
            System.out.println("==================================");
        };
    }

    private void addQuestion(
            QuestionRepository repository,
            Exam exam,
            String questionText,
            String optionA,
            String optionB,
            String optionC,
            String optionD,
            String correctAnswer) {

        Question question = new Question();

        question.setExam(exam);
        question.setQuestionText(questionText);
        question.setOptionA(optionA);
        question.setOptionB(optionB);
        question.setOptionC(optionC);
        question.setOptionD(optionD);
        question.setCorrectAnswer(correctAnswer);

        repository.save(question);
    }
}