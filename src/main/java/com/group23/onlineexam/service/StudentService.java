package com.group23.onlineexam.service;

import com.group23.onlineexam.model.Student;
import com.group23.onlineexam.repository.StudentRepository;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student registerStudent(String name, String usn) {
        Student student = new Student(name, usn);
        return studentRepository.save(student);
    }
}