package com.example.placement.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.placement.entity.Progress;
import com.example.placement.repository.ProgressRepository;

@Service
public class ProgressService {

    private ProgressRepository repo;

    public ProgressService(ProgressRepository repo) {
        this.repo = repo;
    }

    public Progress addProgress(Progress progress) {
        return repo.save(progress);
    }

    public List<Progress> getProgress() {
        return repo.findAll();
    }
    public void deleteProgress(int id) {
        repo.deleteById(id);
    }
    public Progress updateProgress(int id, Progress progress) {
        progress.setId(id);
        return repo.save(progress);
    }
    public int getSolvedCount(int studentId) {
        return repo.findByStudentIdAndSolvedTrue(studentId).size();
    }
    public List<Progress> getSolvedProgress() {
        return repo.findByStudentIdAndSolvedTrue(1);
    }
}