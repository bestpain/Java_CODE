package com.hackerearth.fullstack.backend.service;

import com.hackerearth.fullstack.backend.model.CalorieLimit;
import com.hackerearth.fullstack.backend.model.User;
import com.hackerearth.fullstack.backend.repository.CalorieLimitRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class DayCalorieLimitService {

    @Autowired
    private CalorieLimitRepository calorieLimitRepository;

    public CalorieLimit getLimitForGivenDate(LocalDate date, User user) {
        CalorieLimit calorieLimit = calorieLimitRepository.findCalorieLimitByLocalDateAndUser_Id(date,user.getId());
        if(calorieLimit != null) {
            return calorieLimit;
        }
        return calorieLimitRepository.save(new CalorieLimit(0, date, user));
    }
}
