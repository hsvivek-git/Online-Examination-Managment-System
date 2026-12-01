package com.group23.onlineexam.service;

import com.group23.onlineexam.model.Result;
import com.group23.onlineexam.repository.ResultRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ResultService {

    private final ResultRepository resultRepository;

    public ResultService(ResultRepository resultRepository) {
        this.resultRepository = resultRepository;
    }

    public Result saveResult(Result result) {
        return resultRepository.save(result);
    }

    public List<Result> getResultsByStudent(String studentUsn) {
        return resultRepository
                .findByStudentUsnOrderBySubmittedAtDesc(studentUsn);
    }
}