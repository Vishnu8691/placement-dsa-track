package com.example.placement.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.placement.entity.DSAProblem;
import com.example.placement.repository.DSAProblemRepository;

@Service
public class DSAProblemService {

    private DSAProblemRepository repo;

    public DSAProblemService(DSAProblemRepository repo) {
        this.repo = repo;
    }

    public DSAProblem addProblem(DSAProblem problem) {
        return repo.save(problem);
    }

    public List<DSAProblem> getProblems() {
        return repo.findAll();
    }
    public List<DSAProblem> searchByTopic(String topic) {
        return repo.findByTopic(topic);
    }
    public List<DSAProblem> searchByDifficulty(String difficulty) {
        return repo.findByDifficulty(difficulty);
    }
    public List<DSAProblem> sortByTitle() {
        return repo.findAllByOrderByTitleAsc();
    }
}