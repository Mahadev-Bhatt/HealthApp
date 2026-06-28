package com.vilt.brahmaputra.diet.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.math.BigDecimal;
import java.sql.Timestamp;

//Ignore Hibernate proxy fields during JSON serialization
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
//Marks this class as a JPA entity → maps to a database table.
@Entity
//Specifies the exact table name (food_items).
@Table(name = "food_items")
// Lombok generates getters, setters, and constructors
@Getter
@Setter
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FoodItem {

	//Marks the primary key column.
    @Id
    //Maps this field to DB column id.
    @Column(name = "id", columnDefinition = "CHAR(36)", length = 36)
    private String id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "brand")
    private String brand;

    @Column(name = "serving_size_g")
    private BigDecimal servingSizeG;

    @Column(name = "calories_per_100g")
    private BigDecimal caloriesPer100g;

    @Column(name = "proteins_g_per_100g")
    private BigDecimal proteinsGPer100g;

    @Column(name = "carbs_g_per_100g")
    private BigDecimal carbsGPer100g;

    @Column(name = "fats_g_per_100g")
    private BigDecimal fatsGPer100g;

    @Column(name = "fiber_g_per_100g")
    private BigDecimal fiberGPer100g;

    @Column(name = "external_id")
    private String externalId;

    //Hibernate automatically fills this field when the record is created.
    @CreationTimestamp
    @Column(name = "created_at")
    private Timestamp createdAt;
}