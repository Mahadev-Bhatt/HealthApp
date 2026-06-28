package com.vilt.brahmaputra.diet.service;

import com.vilt.brahmaputra.diet.dto.MealDto;
import com.vilt.brahmaputra.diet.entity.FoodItem;
import com.vilt.brahmaputra.diet.entity.Meal;
import com.vilt.brahmaputra.diet.exception.ResourceNotFoundException;
import com.vilt.brahmaputra.diet.repository.FoodItemRepository;
import com.vilt.brahmaputra.diet.repository.MealRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

import java.util.UUID;

@Service
public class DietService {
    //Logger: Used for structured logging (helps debugging & monitoring).
    private static final Logger logger = LoggerFactory.getLogger(DietService.class);

    @Autowired
    private FoodItemRepository foodRepo;

    @Autowired
    private MealRepository mealRepo;


    /*
      Adds a new FoodItem to the database.
      @param food - the FoodItem entity containing food details.
      @return the saved FoodItem entity with an assigned ID.
     */
    public FoodItem addFood(FoodItem food) {
        logger.info("Adding new food item: {} (brand: {})", food.getName(), food.getBrand());
        return foodRepo.save(food);
    }

    /*
      Logs a meal for a specific user.
      Steps:
      1. Fetch the FoodItem from DB using its ID.
      2. Calculate total calories based on quantity and calories per 100g.
      3. Create a new Meal entity with all details.
      4. Save the Meal to the database.
      @param dto - Data Transfer Object containing meal info (foodItemId, quantity, notes, etc.).
      @param userId - the ID of the user logging the meal.
      @return the saved Meal entity.
     */
    public Meal logMeal(MealDto dto, String userId) {
        logger.info("Logging meal for userId {} with foodItem {} and quantity {}g",
                userId, dto.getFoodItemId(), dto.getQuantityG());

        // Step 1: Fetch food item from DB or throw exception if not found
        FoodItem foodItem = foodRepo.findById(dto.getFoodItemId())
                .orElseThrow(() -> new ResourceNotFoundException("Food item not found"));

        // Step 2: Calculate total calories = (calories per 100g × quantity) ÷ 100
        BigDecimal totalCalories = foodItem.getCaloriesPer100g()
                .multiply(dto.getQuantityG())
                .divide(BigDecimal.valueOf(100));

        // Step 3: Create a new Meal entity and set its properties
        Meal meal = new Meal();
        meal.setId(UUID.randomUUID().toString()); // generate UUID
        meal.setUserId(userId);
        meal.setFoodItem(foodItem);
        meal.setQuantity_g(dto.getQuantityG());
        meal.setTotalCalories(totalCalories);
        meal.setMealType(dto.getMealType());
        meal.setNotes(dto.getNotes());
        meal.setCreatedAt(new Timestamp(System.currentTimeMillis())); // optional (can rely on @CreationTimestamp)

        logger.info("Meal logged successfully for userId {} with totalCalories {}", userId, totalCalories);

        // Step 4: Save and return the meal
        return mealRepo.save(meal);
    }

    /*
      Fetches all meals for a given user on a specific date.
      @param userId - ID of the user.
      @param date - date for which meals are to be fetched.
      @return list of Meal entities logged on that date.
     */
    public List<Meal> getMealsByDate(String userId, LocalDate date) {
        logger.info("Fetching meals for userId {} on date {}", userId, date);

        // Create timestamp range from start of the day to start of the next day
        Timestamp start = Timestamp.valueOf(date.atStartOfDay());
        Timestamp end = Timestamp.valueOf(date.plusDays(1).atStartOfDay());

        // Fetch meals in that range
        List<Meal> meals = mealRepo.findByUserIdAndCreatedAtBetween(userId, start, end);
        logger.info("Found {} meals for userId {} on date {}", meals.size(), userId, date);
        return meals;
    }

    /*
       Calculates total calories consumed by a user on a specific date.
       @param userId - ID of the user.
       @param date - date for which calories are calculated.
       @return BigDecimal representing total calories for that day.
     */
    public BigDecimal getDailyCalories(String userId, LocalDate date) {
        logger.info("Calculating daily calories for userId {} on date {}", userId, date);

        // Create timestamp range for the day
        Timestamp start = Timestamp.valueOf(date.atStartOfDay());
        Timestamp end = Timestamp.valueOf(date.plusDays(1).atStartOfDay());

        // Fetch meals, extract calories, ignore nulls, and sum them up
        BigDecimal totalCalories = mealRepo.findByUserIdAndCreatedAtBetween(userId, start, end).stream()
                .map(Meal::getTotalCalories)
                .filter(Objects::nonNull)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        logger.info("Total calories for userId {} on date {} = {}", userId, date, totalCalories);
        return totalCalories;
    }
}
       