package com.vilt.brahmaputra.diet.controller;


import com.vilt.brahmaputra.diet.dto.FoodItemDto;
import com.vilt.brahmaputra.diet.dto.MealDto;
import com.vilt.brahmaputra.diet.entity.FoodItem;
import com.vilt.brahmaputra.diet.entity.Meal;
import com.vilt.brahmaputra.diet.service.DietService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.vilt.brahmaputra.diet.entity.FoodItem;
import com.vilt.brahmaputra.diet.entity.Meal;
import com.vilt.brahmaputra.diet.service.DietService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;


@RestController                // Marks this class as a REST controller → handles HTTP requests & returns JSON
@RequestMapping("/api/diet")  // Base URL for all endpoints in this controller
@CrossOrigin(origins = "*")   // Allows cross-origin requests (important for frontend requests)
public class DietController {

    private static final Logger logger = LoggerFactory.getLogger(DietController.class);

    @Autowired
    private DietService dietService; // Injects the service layer

    // Constructor injection (best practice, though @Autowired works too)
    public DietController(DietService dietService) {
        this.dietService = dietService;
    }

    /**
     * POST /api/diet/foods
     * Adds a new FoodItem based on the provided FoodItemDto.
     * 
     * @param dto - Data Transfer Object carrying food details.
     * @return ResponseEntity with saved FoodItem.
     */
    @PostMapping("/foods")
    public ResponseEntity<FoodItem> addFood(@RequestBody FoodItemDto dto) {
        logger.info("Request to add new food item: {}", dto.getName());

        // Validate input
        if (dto == null || dto.getName() == null || dto.getName().trim().isEmpty()) {
            return ResponseEntity.badRequest().body(null);
        }

        // Map DTO → Entity
        FoodItem foodItem = new FoodItem();
        String id = (dto.getId() == null || dto.getId().isBlank()) ? UUID.randomUUID().toString() : dto.getId();
        foodItem.setId(id);
        foodItem.setName(dto.getName());
        foodItem.setBrand(dto.getBrand());
        foodItem.setExternalId(dto.getExternalId());
        foodItem.setServingSizeG(dto.getServingSizeG());
        foodItem.setCaloriesPer100g(dto.getCaloriesPer100g());
        foodItem.setProteinsGPer100g(dto.getProteinsGPer100g());
        foodItem.setCarbsGPer100g(dto.getCarbsGPer100g());
        foodItem.setFatsGPer100g(dto.getFatsGPer100g());
        foodItem.setFiberGPer100g(dto.getFiberGPer100g());

        // Save via service
        FoodItem saved = dietService.addFood(foodItem);
        return ResponseEntity.ok(saved);
    }

    /**
     * POST /api/diet/log
     * Logs a meal for a given user.
     * 
     * @param dto - MealDto containing food item ID, quantity, meal type, etc.
     * @param userId - ID of the user logging the meal.
     * @return ResponseEntity with the saved Meal.
     */
    @PostMapping("/log")
    public ResponseEntity<Meal> logMeal(
            @RequestBody MealDto dto,
            @RequestParam("userId") String userId) {
        logger.info("Request to log meal for userId {}", userId);

        // Basic validation
        if (dto == null || dto.getFoodItemId() == null || dto.getFoodItemId().trim().isEmpty() || dto.getQuantityG() == null) {
            return ResponseEntity.badRequest().body(null);
        }

        // Delegate to service
        Meal saved = dietService.logMeal(dto, userId);
        return ResponseEntity.ok(saved);
    }

    /**
     * GET /api/diet/log/{date}?userId=123
     * Fetches all meals logged by a user on a specific date.
     * 
     * @param date - The date to fetch meals for.
     * @param userId - The ID of the user.
     * @return ResponseEntity containing a list of meals.
     */
    @GetMapping("/log/{date}")
    public ResponseEntity<List<Meal>> getMealsByDate(
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
            @RequestParam("userId") String userId) {
        logger.info("Request to fetch meals for userId {} on date {}", userId, date);
        List<Meal> meals = dietService.getMealsByDate(userId, date);
        return ResponseEntity.ok(meals);
    }

    /**
     * GET /api/diet/summary/{date}?userId=123
     * Fetches total daily calories for a user on a specific date.
     * 
     * @param date - The date to calculate calories for.
     * @param userId - The ID of the user.
     * @return ResponseEntity with total calories consumed that day.
     */
    @GetMapping("/summary/{date}")
    public ResponseEntity<BigDecimal> getDailyCalories(
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
            @RequestParam("userId") String userId) {
        logger.info("Request to fetch daily calories for userId {} on date {}", userId, date);
        BigDecimal totalCalories = dietService.getDailyCalories(userId, date);
        return ResponseEntity.ok(totalCalories);
}
}