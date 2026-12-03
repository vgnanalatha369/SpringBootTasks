package com.college.food.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import com.college.food.entity.FoodOrder;
import com.college.food.service.FoodOrderService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/orders")
public class FoodOrderController {

    private final FoodOrderService service;

    public FoodOrderController(FoodOrderService service) {
        this.service = service;
    }

    @PostMapping
    public FoodOrder placeOrder(@Valid @RequestBody FoodOrder order) {
        return service.placeOrder(order);
    }

    @GetMapping
    public List<FoodOrder> getAllOrders() {
        return service.getAllOrders();
    }

    @GetMapping("/{id}")
    public FoodOrder getOrderById(@PathVariable int id) {
        return service.getOrderById(id);
    }

    @PutMapping("/{id}")
    public FoodOrder updateOrder(
            @PathVariable int id,
            @Valid @RequestBody FoodOrder order) {

        return service.updateOrder(id, order);
    }

    @DeleteMapping("/{id}")
    public String deleteOrder(@PathVariable int id) {

        service.deleteOrder(id);
        return "Order deleted successfully";
    }

    @GetMapping("/customer/{name}")
    public List<FoodOrder> getOrdersByCustomer(@PathVariable String name) {
        return service.getOrdersByCustomer(name);
    }

    @GetMapping("/status/{status}")
    public List<FoodOrder> getOrdersByStatus(@PathVariable String status) {
        return service.getOrdersByStatus(status);
    }

    @GetMapping("/date/{date}")
    public List<FoodOrder> getOrdersByDate(
            @PathVariable
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {

        return service.getOrdersByDate(date);
    }
}