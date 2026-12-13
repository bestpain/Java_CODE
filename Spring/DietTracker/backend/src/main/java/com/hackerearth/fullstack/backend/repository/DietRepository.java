package com.hackerearth.fullstack.backend.repository;

import com.hackerearth.fullstack.backend.model.Diet;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;

public interface DietRepository extends JpaRepository<Diet, Long> {
    Diet findDietByLocalDateAndUser_Id(LocalDate date, Long id);
}
