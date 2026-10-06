package com.example.placement.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.placement.entity.DSAProblem;
import com.example.placement.service.DSAProblemService;

@RestController
@RequestMapping("/problems")
public class DSAProblemController {

    private DSAProblemService service;

    public DSAProblemController(DSAProblemService service) {
        this.service = service;
    }

    @PostMapping
    public DSAProblem addProblem(@RequestBody DSAProblem problem) {
        return service.addProblem(problem);
    }

    @GetMapping
    public List<DSAProblem> getProblems() {
        return service.getProblems();
    }
    @GetMapping("/search")
    public List<DSAProblem> searchByTopic(@RequestParam String topic) {
        return service.searchByTopic(topic);
    }
    @GetMapping("/sort")
    public List<DSAProblem> sortByTitle() {
        return service.sortByTitle();
    }
    @GetMapping("/search/difficulty")
    public List<DSAProblem> searchByDifficulty(@RequestParam String difficulty) {
        return service.searchByDifficulty(difficulty);
    }
}