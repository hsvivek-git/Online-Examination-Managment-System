package com.group23.onlineexam.repository;

import com.group23.onlineexam.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {

}