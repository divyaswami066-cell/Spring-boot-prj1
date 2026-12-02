package com.example.demo.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.demo.Model.ProductEntity;
import com.example.demo.Service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @PostMapping
    public ProductEntity addProduct(@RequestBody ProductEntity product) {
        return service.addProduct(product);
    }

    @GetMapping
    public List<ProductEntity> getAllProducts() {
        return service.getAllProducts();
    }

    @GetMapping("/{id}")
    public ProductEntity getProductById(@PathVariable int id) {
        return service.getProductById(id);
    }

    @PutMapping("/{id}")
    public ProductEntity updateProduct(
            @PathVariable int id,
            @RequestBody ProductEntity product) {
        return service.updateProduct(id, product);
    }

    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable int id) {
        return service.deleteProduct(id);
    }

    @GetMapping("/category/{category}")
    public List<ProductEntity> getByCategory(
            @PathVariable String category) {
        return service.getByCategory(category);
    }

    @GetMapping("/brand/{brand}")
    public List<ProductEntity> getByBrand(
            @PathVariable String brand) {
        return service.getByBrand(brand);
    }

    @GetMapping("/low-stock/{quantity}")
    public List<ProductEntity> getLowStock(
            @PathVariable int quantity) {
        return service.getLowStock(quantity);
    }

    @GetMapping("/available")
    public List<ProductEntity> getAvailableProducts() {
        return service.getAvailableProducts();
    }
}