package com.group23.onlineexam.repository;

import com.group23.onlineexam.model.Result;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ResultRepository extends JpaRepository<Result, Long> {

    List<Result> findByStudentUsnOrderBySubmittedAtDesc(String studentUsn);

}