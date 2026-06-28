package com.vilt.brahmaputra.diet.dto;


import com.fasterxml.jackson.annotation.JsonProperty;

import com.vilt.brahmaputra.diet.entity.MealType;
import lombok.*;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor

@Builder
public class MealDto {
    private String id;

    @JsonProperty("user_id")
    private String userId;

    @JsonProperty("food_item_id")
    private String foodItemId;

    @JsonProperty("quantity_g")
    private BigDecimal quantityG;

    @JsonProperty("meal_type")
    private MealType mealType;
    
    @JsonProperty("notes")
	private String notes;

}