package com.example.demo.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.DAO.ProductDAO;
import com.example.demo.Model.ProductEntity;

@Service
public class ProductService {

    private final ProductDAO dao;

    public ProductService(ProductDAO dao) {
        this.dao = dao;
    }

    public ProductEntity addProduct(ProductEntity product) {
        validateProduct(product);

        product.setAvailability(product.getQuantity() > 0);

        return dao.addProduct(product);
    }

    public List<ProductEntity> getAllProducts() {
        return dao.getAllProducts();
    }

    public ProductEntity getProductById(int id) {
        return dao.getProductById(id);
    }

    public ProductEntity updateProduct(int id, ProductEntity product) {
        validateProduct(product);

        ProductEntity existing = dao.getProductById(id);

        if (existing == null) {
            return null;
        }

        existing.setProductName(product.getProductName());
        existing.setCategory(product.getCategory());
        existing.setBrand(product.getBrand());
        existing.setPrice(product.getPrice());
        existing.setQuantity(product.getQuantity());
        existing.setSupplierName(product.getSupplierName());

        existing.setAvailability(product.getQuantity() > 0);

        return dao.updateProduct(existing);
    }

    public String deleteProduct(int id) {
        ProductEntity existing = dao.getProductById(id);

        if (existing == null) {
            return "Product not found";
        }

        dao.deleteProduct(id);
        return "Product deleted successfully";
    }

    public List<ProductEntity> getByCategory(String category) {
        return dao.getByCategory(category);
    }

    public List<ProductEntity> getByBrand(String brand) {
        return dao.getByBrand(brand);
    }

    public List<ProductEntity> getLowStock(int quantity) {
        return dao.getLowStock(quantity);
    }

    public List<ProductEntity> getAvailableProducts() {
        return dao.getAvailableProducts();
    }

    private void validateProduct(ProductEntity product) {
        if (product.getPrice() <= 0) {
            throw new IllegalArgumentException(
                "Product price must be greater than zero"
            );
        }

        if (product.getQuantity() < 0) {
            throw new IllegalArgumentException(
                "Product quantity cannot be negative"
            );
        }

        if (product.getProductName() == null
                || product.getProductName().isBlank()) {
            throw new IllegalArgumentException(
                "Product name is required"
            );
        }

        if (product.getCategory() == null
                || product.getCategory().isBlank()) {
            throw new IllegalArgumentException(
                "Product category is required"
            );
        }
    }
}