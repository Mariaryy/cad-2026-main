package com.example.demo.repository;

import com.example.demo.entity.FitnessClient;  // ← импорт
import org.springframework.data.jpa.repository.JpaRepository;

public interface FitnessRepository extends JpaRepository<FitnessClient, Long> {
}