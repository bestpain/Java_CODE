package com.hackerearth.fullstack.backend.controller;

import com.hackerearth.fullstack.backend.dto.request.FoodRequest;
import com.hackerearth.fullstack.backend.exception.CustomException;
import com.hackerearth.fullstack.backend.model.Food;
import com.hackerearth.fullstack.backend.repository.FoodRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

import static com.hackerearth.fullstack.backend.utils.Constants.*;

@RestController
@RequestMapping("/api/v1/food")
@CrossOrigin(origins = "*")
public class FoodController {

    @Autowired
    private FoodRepository foodRepository;

    /**
     * This API endpoint accepts a food item to be added to the database
     * @param  foodRequest object to accept the food item parameters
     * @return Food object that is saved in the database
     * @throws CustomException
     * 1. if name of item is null then return custom exception with the constant
     * FOOD_NAME_CANNOT_BE_NULL_MESSAGE as message and constant FOOD_NAME_CANNOT_BE_NULL as code.
     * 2. if name of item is empty then return custom exception with the constant
     * FOOD_NAME_CANNOT_BE_EMPTY_MESSAGE as message and constant FOOD_NAME_CANNOT_BE_EMPTY as code.
     * 3. if calories is zero or negative then return custom exception with the constant
     * FOOD_CALORIES_CANNOT_BE_ZERO_OR_NEGATIVE_MESSAGE and constant FOOD_CALORIES_CANNOT_BE_ZERO_OR_NEGATIVE as code.
     * @apiNote All the constants are available through the Constants class in utils folder.
     */
    @PostMapping
    Food submitFoodItem(@RequestBody FoodRequest foodRequest) throws CustomException{
        return new Food();
    }

    /**
     * This API endpoint returns a list of all food items that are stored in the database
     * @return List of food items fetched from database
     */
    @GetMapping
    List<Food> getAllFoodItems() {
        return new ArrayList<>();
    }
}
