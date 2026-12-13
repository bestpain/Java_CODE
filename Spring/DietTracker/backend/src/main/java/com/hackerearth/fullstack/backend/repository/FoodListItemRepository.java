package com.hackerearth.fullstack.backend.repository;

import com.hackerearth.fullstack.backend.model.FoodListItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FoodListItemRepository extends JpaRepository<FoodListItem, Long> {
}
