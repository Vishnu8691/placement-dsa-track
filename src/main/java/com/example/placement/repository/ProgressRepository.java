package com.example.placement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.placement.entity.Progress;
import java.util.*;

public interface ProgressRepository extends JpaRepository<Progress, Integer> {
	List<Progress> findByStudentIdAndSolvedTrue(int studentId);
	List<Progress> findBySolvedTrue();

}