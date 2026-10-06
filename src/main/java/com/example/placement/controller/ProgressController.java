package com.example.placement.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.placement.entity.Progress;
import com.example.placement.service.ProgressService;

@RestController
@RequestMapping("/progress")
public class ProgressController {

    private ProgressService service;

    public ProgressController(ProgressService service) {
        this.service = service;
    }

    @PostMapping
    public Progress addProgress(@RequestBody Progress progress) {
        return service.addProgress(progress);
    }
    @PutMapping("/{id}")
    public Progress updateProgress(@PathVariable int id, @RequestBody Progress progress) {
        return service.updateProgress(id, progress);
    }
    @DeleteMapping("/{id}")
    public String deleteProgress(@PathVariable int id) {
        service.deleteProgress(id);
        return "Progress deleted";
    }
    @GetMapping
    public List<Progress> getProgress() {
        return service.getProgress();
    }
    @GetMapping("/student/{studentId}")
    public int getSolvedCount(@PathVariable int studentId) {
        return service.getSolvedCount(studentId);
    }
    @GetMapping("/solved")
    public List<Progress> getSolvedProgress() {
        return service.getSolvedProgress();
    }
}