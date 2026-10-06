package com.example.placement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

import com.example.placement.entity.DSAProblem;

public interface DSAProblemRepository extends JpaRepository<DSAProblem, Integer> {
	List<DSAProblem> findByTopic(String topic);
	List<DSAProblem> findByDifficulty(String difficulty);
	List<DSAProblem> findAllByOrderByTitleAsc();

}