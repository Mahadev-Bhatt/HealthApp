package com.vilt.brahmaputra.diet.repository;


import com.google.common.base.Optional;
import com.vilt.brahmaputra.diet.entity.FoodItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;



//Marks this as a Spring repository (data access layer)
@Repository
public interface FoodItemRepository extends JpaRepository<FoodItem, String> {
	// Finds a FoodItem by name and brand.
	// Returns Optional: empty if no match found, or the FoodItem if present.
	// Safer than returning null (prevents NullPointerException).
    Optional<FoodItem> findByNameAndBrand(String name, String brand); //SELECT * FROM food_items WHERE name = ? AND brand = ?


}

