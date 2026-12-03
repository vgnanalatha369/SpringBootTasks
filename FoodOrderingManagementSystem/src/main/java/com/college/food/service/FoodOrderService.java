package com.college.food.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.college.food.dao.FoodOrderDAO;
import com.college.food.entity.FoodOrder;

@Service
public class FoodOrderService {

    private final FoodOrderDAO dao;

    public FoodOrderService(FoodOrderDAO dao) {
        this.dao = dao;
    }

    public FoodOrder placeOrder(FoodOrder order) {

        validateOrder(order);

        order.setTotalAmount(order.getQuantity() * order.getPrice());

        if (order.getOrderStatus() == null || order.getOrderStatus().isBlank()) {
            order.setOrderStatus("PENDING");
        }

        validateStatus(order.getOrderStatus());

        return dao.save(order);
    }

    public List<FoodOrder> getAllOrders() {
        return dao.findAll();
    }

    public FoodOrder getOrderById(int id) {

        return dao.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found with ID: " + id));
    }

    public FoodOrder updateOrder(int id, FoodOrder updatedOrder) {

        FoodOrder existingOrder = getOrderById(id);

        validateOrder(updatedOrder);

        existingOrder.setCustomerName(updatedOrder.getCustomerName());
        existingOrder.setPhoneNumber(updatedOrder.getPhoneNumber());
        existingOrder.setFoodName(updatedOrder.getFoodName());
        existingOrder.setQuantity(updatedOrder.getQuantity());
        existingOrder.setPrice(updatedOrder.getPrice());
        existingOrder.setTotalAmount(
                updatedOrder.getQuantity() * updatedOrder.getPrice()
        );
        existingOrder.setOrderDate(updatedOrder.getOrderDate());

        if (updatedOrder.getOrderStatus() != null &&
                !updatedOrder.getOrderStatus().isBlank()) {
            validateStatus(updatedOrder.getOrderStatus());
            existingOrder.setOrderStatus(updatedOrder.getOrderStatus().toUpperCase());
        }

        return dao.save(existingOrder);
    }

    public void deleteOrder(int id) {

        getOrderById(id);
        dao.deleteById(id);
    }

    public List<FoodOrder> getOrdersByCustomer(String name) {
        return dao.findByCustomerName(name);
    }

    public List<FoodOrder> getOrdersByStatus(String status) {

        validateStatus(status);
        return dao.findByOrderStatus(status);
    }

    public List<FoodOrder> getOrdersByDate(LocalDate date) {
        return dao.findByOrderDate(date);
    }

    private void validateOrder(FoodOrder order) {

        if (order.getQuantity() < 1) {
            throw new RuntimeException("Quantity must be at least 1");
        }

        if (order.getPrice() <= 0) {
            throw new RuntimeException("Price must be greater than zero");
        }

        if (order.getCustomerName() == null || order.getCustomerName().isBlank()) {
            throw new RuntimeException("Customer name is required");
        }

        if (order.getPhoneNumber() == null || order.getPhoneNumber().isBlank()) {
            throw new RuntimeException("Phone number is required");
        }

        if (order.getFoodName() == null || order.getFoodName().isBlank()) {
            throw new RuntimeException("Food name is required");
        }

        if (order.getOrderDate() == null) {
            throw new RuntimeException("Order date is required");
        }
    }

    private void validateStatus(String status) {

        if (status == null) {
            throw new RuntimeException("Order status is required");
        }

        String value = status.toUpperCase();

        if (!value.equals("PENDING") &&
                !value.equals("PREPARING") &&
                !value.equals("DELIVERED") &&
                !value.equals("CANCELLED")) {

            throw new RuntimeException(
                    "Status must be PENDING, PREPARING, DELIVERED or CANCELLED"
            );
        }
    }
}