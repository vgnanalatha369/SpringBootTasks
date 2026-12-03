package com.college.food.dao;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.college.food.entity.FoodOrder;
import com.college.food.repository.FoodOrderRepository;

@Repository
public class FoodOrderDAO {

    private final FoodOrderRepository repository;

    public FoodOrderDAO(FoodOrderRepository repository) {
        this.repository = repository;
    }

    public FoodOrder save(FoodOrder order) {
        return repository.save(order);
    }

    public List<FoodOrder> findAll() {
        return repository.findAll();
    }

    public Optional<FoodOrder> findById(int id) {
        return repository.findById(id);
    }

    public void deleteById(int id) {
        repository.deleteById(id);
    }

    public List<FoodOrder> findByCustomerName(String name) {
        return repository.findByCustomerNameContainingIgnoreCase(name);
    }

    public List<FoodOrder> findByOrderStatus(String status) {
        return repository.findByOrderStatusIgnoreCase(status);
    }

    public List<FoodOrder> findByOrderDate(LocalDate date) {
        return repository.findByOrderDate(date);
    }
}