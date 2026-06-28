package com.vilt.brahmaputra.diet.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.sql.Timestamp;

// Ignore Hibernate proxy fields when converting to JSON
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
// Marks this class as a JPA entity (maps to a database table)
@Entity
// Specifies the table name in the database
@Table(name = "meals")
// Lombok generates getters, setters, and constructors
@Getter
@Setter
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Meal {

    // Primary key column with CHAR(36) length (UUID style ID)
    @Id
    @Column(name = "id", columnDefinition = "CHAR(36)", length = 36)
    private String id;

    // Foreign key column storing the user’s ID (UUID style)
    @Column(name = "user_id", columnDefinition = "CHAR(36)", length = 36)
    private String userId;

    // Enum stored as STRING in DB (e.g., BREAKFAST, LUNCH, DINNER)
    @Enumerated(EnumType.STRING)
    @Column(name = "meal_type")
    private MealType mealType;

    // Total calories for this meal (cannot be null)
    @Column(name = "total_calories", nullable = false)
    private BigDecimal totalCalories;

    // Optional notes about the meal
    @Column(name = "notes")
    private String notes;

    // Timestamp automatically set when the record is created
    @CreationTimestamp
    @Column(name = "created_at")
    private Timestamp createdAt;

    // Relationship: many meals can be linked to one food item
    // LAZY fetch → food item is loaded only when accessed to avoid unnecessary joins.
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "food_item_id", nullable = false, referencedColumnName = "id")
    private FoodItem foodItem;

    // Quantity of food item in grams for this meal (cannot be null)
    @Column(name = "quantity_g", nullable = false)
    private BigDecimal quantity_g;
}
