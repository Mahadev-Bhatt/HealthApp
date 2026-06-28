package com.vilt.brahmaputra.diet.repository;

import com.vilt.brahmaputra.diet.entity.Meal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.sql.Timestamp;
import java.util.List;

//Marks this as a Spring repository
@Repository
public interface MealRepository extends JpaRepository<Meal, String> {
    List<Meal> findByUserIdAndCreatedAtBetween(String userId, Timestamp start, Timestamp end);
}
