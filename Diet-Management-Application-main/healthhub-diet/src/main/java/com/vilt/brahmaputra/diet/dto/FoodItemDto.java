package com.vilt.brahmaputra.diet.dto;


import lombok.*;

import java.math.BigDecimal;

@Data                   // generates getters, setters, equals, hashCode, toString
@NoArgsConstructor      // generates no-args constructor
@AllArgsConstructor     // generates all-args constructor
public class FoodItemDto {

	private String id;
    private String name;
    private String brand;

    private BigDecimal servingSizeG;
    private BigDecimal caloriesPer100g;
    private BigDecimal proteinsGPer100g;
    private BigDecimal carbsGPer100g;
    private BigDecimal fatsGPer100g;
    private BigDecimal fiberGPer100g;

    private String externalId;
}
