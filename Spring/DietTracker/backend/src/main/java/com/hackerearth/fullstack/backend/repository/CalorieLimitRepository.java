package com.hackerearth.fullstack.backend.repository;

import com.hackerearth.fullstack.backend.model.CalorieLimit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;

public interface CalorieLimitRepository extends JpaRepository<CalorieLimit, Long> {
    CalorieLimit findCalorieLimitByLocalDateAndUser_Id(LocalDate date, Long userId);
}
