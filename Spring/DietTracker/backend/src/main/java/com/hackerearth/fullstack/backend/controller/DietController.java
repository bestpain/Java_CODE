package com.hackerearth.fullstack.backend.controller;

import com.hackerearth.fullstack.backend.dto.request.DietRequest;
import com.hackerearth.fullstack.backend.dto.response.DietCalculateResponse;
import com.hackerearth.fullstack.backend.dto.response.MessageResponse;
import com.hackerearth.fullstack.backend.exception.CustomException;
import com.hackerearth.fullstack.backend.model.CalorieLimit;
import com.hackerearth.fullstack.backend.model.Diet;
import com.hackerearth.fullstack.backend.model.User;
import com.hackerearth.fullstack.backend.repository.CalorieLimitRepository;
import com.hackerearth.fullstack.backend.repository.DietRepository;
import com.hackerearth.fullstack.backend.repository.FoodListItemRepository;
import com.hackerearth.fullstack.backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

import static com.hackerearth.fullstack.backend.utils.Constants.*;

@RestController
@RequestMapping("/api/v1/diet")
@CrossOrigin(value = "*")
public class DietController {

    @Autowired
    private DietRepository dietRepository;

    @Autowired
    private UserService userService;

    @Autowired
    private CalorieLimitRepository calorieLimitRepository;

    @Autowired
    private FoodListItemRepository foodListItemRepository;

    /**
     * This API endpoint is used to set the diet for a particular day. If a diet for the day already
     * exists then update that object, else create a new object and save.
     * @param  dietRequest object to accept diet parameters
     * @return ResponseEntity with saved messageResponse as body with constant DIET_FOUND_AND_MODIFIED as message
     * and status FOUND (302) if updated, else constant DIET_CREATED as message and status CREATED (201)
     * @throws CustomException
     * 1. if provided food list is null then return custom exception with the constant
     * FOOD_LIST_CANNOT_BE_NULL_MESSAGE as message and constant FOOD_LIST_CANNOT_BE_NULL
     * as code.
     * 2. if date is null then return custom exception with the constant DATE_CANNOT_BE_NULL_MESSAGE
     * as message and constant DATE_CANNOT_BE_NULL as code.
     * @apiNote The UserService, foodListItemRepository and CalorieLimitRepository contain functions to
     *          complete the above tasks.
     *          All the constants are available through the Constants class in utils folder.
     */
    @PostMapping
    ResponseEntity<MessageResponse> postDiet(@RequestBody DietRequest dietRequest) throws CustomException {
        return ResponseEntity.ok().body(new MessageResponse());
    }

    /**
     * This API endpoint returns the Diet for given date stored in the database
     * @return ResponseEntity with stored diet as body and status FOUND (302). Also set the calorieLimit of the
     * diet object if one is found for the given date.
     * @throws CustomException
     * 1. if diet is not found then return custom exception with constants DIET_WAS_NOT_FOUND_MESSAGE
     * as message and DIET_WAS_NOT_FOUND as code
     * @apiNote The UserService and CalorieLimitRepository contain functions to complete the above tasks.
     *          All the constants are available through the Constants class in utils folder.
     */
    @GetMapping
    ResponseEntity<Diet> getDiet(@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) throws CustomException {
        return ResponseEntity.ok().body(new Diet());
    }


    /**
     * This API endpoint returns the total Calories consumed based on diet stored in the database for the given
     * date.
     * @return ResponseEntity with dietCalculateResponse as body and status FOUND (302)
     * @throws CustomException
     * 1. if diet is not found then return custom exception with constants DIET_WAS_NOT_FOUND_MESSAGE
     * as message and DIET_WAS_NOT_FOUND as code
     * @apiNote The UserService and CalorieLimitRepository contain functions to complete the above tasks.
     *          All the constants are available through the Constants class in utils folder.
     *          Refer the foodListItem class to calculate the total
     */
    @GetMapping("/calculate")
    ResponseEntity<DietCalculateResponse> getCurrentTotal(@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) throws CustomException {
        return ResponseEntity.ok().body(new DietCalculateResponse());
    }

}
