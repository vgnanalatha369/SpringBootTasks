package com.college.food.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.college.food.entity.FoodOrder;

public interface FoodOrderRepository extends JpaRepository<FoodOrder, Integer> {

    List<FoodOrder> findByCustomerNameContainingIgnoreCase(String customerName);

    List<FoodOrder> findByOrderStatusIgnoreCase(String orderStatus);

    List<FoodOrder> findByOrderDate(LocalDate orderDate);
}