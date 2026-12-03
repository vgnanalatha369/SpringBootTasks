package com.college.product.service;

import com.college.product.dao.ProductDAO;
import com.college.product.entity.Product;

import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ProductService {

    private final ProductDAO productDAO;

    public ProductService(ProductDAO productDAO) {
        this.productDAO = productDAO;
    }

    public Product addProduct(Product product) {

        validateProduct(product);

        product.setAvailability(product.getQuantity() > 0);

        return productDAO.save(product);
    }

    public List<Product> getAllProducts() {
        return productDAO.findAll();
    }

    public Product getProductById(int id) {
        return productDAO.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Product not found"
                ));
    }

    public Product updateProduct(int id, Product product) {

        validateProduct(product);

        Product existingProduct = getProductById(id);

        existingProduct.setProductName(product.getProductName());
        existingProduct.setCategory(product.getCategory());
        existingProduct.setBrand(product.getBrand());
        existingProduct.setPrice(product.getPrice());
        existingProduct.setQuantity(product.getQuantity());
        existingProduct.setSupplierName(product.getSupplierName());

        existingProduct.setAvailability(product.getQuantity() > 0);

        return productDAO.save(existingProduct);
    }

    public void deleteProduct(int id) {
        getProductById(id);
        productDAO.deleteById(id);
    }

    public List<Product> getProductsByCategory(String category) {
        return productDAO.findByCategory(category);
    }

    public List<Product> getProductsByBrand(String brand) {
        return productDAO.findByBrand(brand);
    }

    public List<Product> getLowStockProducts(int quantity) {
        return productDAO.findByQuantityLessThan(quantity);
    }

    public List<Product> getAvailableProducts() {
        return productDAO.findAvailableProducts();
    }

    private void validateProduct(Product product) {

        if (product.getPrice() == null || product.getPrice() <= 0) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Price must be greater than zero"
            );
        }

        if (product.getQuantity() == null || product.getQuantity() < 0) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Quantity cannot be negative"
            );
        }
    }
}