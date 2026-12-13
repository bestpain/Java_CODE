package com.hackerearth.fullstack.backend.controller;

import com.hackerearth.fullstack.backend.dto.request.CalorieLimitRequest;
import com.hackerearth.fullstack.backend.exception.CustomException;
import com.hackerearth.fullstack.backend.model.CalorieLimit;
import com.hackerearth.fullstack.backend.model.User;
import com.hackerearth.fullstack.backend.repository.CalorieLimitRepository;
import com.hackerearth.fullstack.backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

import static com.hackerearth.fullstack.backend.utils.Constants.*;

@RestController
@RequestMapping("/api/v1/limit")
@CrossOrigin(value = "*")
public class LimitController {

    @Autowired
    private CalorieLimitRepository calorieLimitRepository;

    @Autowired
    private UserService userService;

    /**
     * This API endpoint is used to set the calorie limit for a particular day. If a limit for the day already
     * exists then update that object, else create a new object and save.
     * @param  calorieLimitRequest object to accept CalorieLimit parameters
     * @return ResponseEntity with saved calorieLimit as body and status OK (200) if updated else CREATED (201)
     * @throws CustomException
     * 1. if provided limit is zero or negative then return custom exception with the constant
     * CALORIE_LIMIT_CANNOT_BE_ZERO_OR_NEGATIVE_MESSAGE as message and constant CALORIE_LIMIT_CANNOT_BE_ZERO_OR_NEGATIVE
     * as code.
     * 2. if date is null then return custom exception with the constant DATE_CANNOT_BE_NULL_MESSAGE
     * as message and constant DATE_CANNOT_BE_NULL as code.
     * @apiNote The UserService and CalorieLimitRepository contain functions to complete the above tasks.
     *          All the constants are available through the Constants class in utils folder.
     */
    @PostMapping
    ResponseEntity<CalorieLimit> setCalorieLimitForGivenDate(@RequestBody CalorieLimitRequest calorieLimitRequest) throws CustomException {
        return ResponseEntity.ok().body(new CalorieLimit());
    }

    /**
     * This API endpoint returns the CalorieLimit for given date stored in the database
     * @return ResponseEntity with stored calorieLimit as body and status FOUND (302)
     * @throws CustomException
     * 1. if calorieLimit is not found then return custom exception with constants
     * DAY_CALORIE_LIMIT_WAS_NOT_FOUND_MESSAGE as message and DAY_CALORIE_LIMIT_WAS_NOT_FOUND as code
     * @apiNote The UserService and CalorieLimitRepository contain functions to complete the above tasks.
     *          All the constants are available through the Constants class in utils folder.
     */
    @GetMapping
    ResponseEntity<CalorieLimit> getCalorieLimit(@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) throws CustomException {
        return ResponseEntity.ok().body(new CalorieLimit());
    }



}
