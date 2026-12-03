package com.college.product.dao;

import com.college.product.entity.Product;
import com.college.product.repository.ProductRepository;

import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class ProductDAO {

    private final ProductRepository repository;

    public ProductDAO(ProductRepository repository) {
        this.repository = repository;
    }

    public Product save(Product product) {
        return repository.save(product);
    }

    public List<Product> findAll() {
        return repository.findAll();
    }

    public Optional<Product> findById(int id) {
        return repository.findById(id);
    }

    public void deleteById(int id) {
        repository.deleteById(id);
    }

    public List<Product> findByCategory(String category) {
        return repository.findByCategory(category);
    }

    public List<Product> findByBrand(String brand) {
        return repository.findByBrand(brand);
    }

    public List<Product> findByQuantityLessThan(int quantity) {
        return repository.findByQuantityLessThan(quantity);
    }

    public List<Product> findAvailableProducts() {
        return repository.findByAvailabilityTrue();
    }
}