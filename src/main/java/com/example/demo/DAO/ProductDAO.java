package com.example.demo.DAO;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.demo.Model.ProductEntity;
import com.example.demo.Repository.ProductRepository;

@Component
public class ProductDAO {

    private final ProductRepository repository;

    public ProductDAO(ProductRepository repository) {
        this.repository = repository;
    }

    public ProductEntity addProduct(ProductEntity product) {
        return repository.save(product);
    }

    public List<ProductEntity> getAllProducts() {
        return repository.findAll();
    }

    public ProductEntity getProductById(int id) {
        return repository.findById(id).orElse(null);
    }

    public ProductEntity updateProduct(ProductEntity product) {
        return repository.save(product);
    }

    public void deleteProduct(int id) {
        repository.deleteById(id);
    }

    public List<ProductEntity> getByCategory(String category) {
        return repository.findByCategoryIgnoreCase(category);
    }

    public List<ProductEntity> getByBrand(String brand) {
        return repository.findByBrandIgnoreCase(brand);
    }

    public List<ProductEntity> getLowStock(int quantity) {
        return repository.findByQuantityLessThan(quantity);
    }

    public List<ProductEntity> getAvailableProducts() {
        return repository.findByAvailabilityTrue();
    }
}