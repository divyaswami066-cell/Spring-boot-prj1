package com.example.demo.Controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Model.FoodOrderEntity;
import com.example.demo.Service.FoodOrderService;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "*")
public class FoodOrderController {

    private final FoodOrderService service;

    public FoodOrderController(FoodOrderService service) {
        this.service = service;
    }

    // Place a new order
    @PostMapping
    public FoodOrderEntity addOrder(
            @RequestBody FoodOrderEntity order) {
        return service.addOrder(order);
    }

    // Get all orders
    @GetMapping
    public List<FoodOrderEntity> getAllOrders() {
        return service.getAllOrders();
    }

    // Get order by ID
    @GetMapping("/{id}")
    public FoodOrderEntity getOrderById(
            @PathVariable Integer id) {
        return service.getOrderById(id);
    }

    // Update order
    @PutMapping("/{id}")
    public FoodOrderEntity updateOrder(
            @PathVariable Integer id,
            @RequestBody FoodOrderEntity order) {
        return service.updateOrder(id, order);
    }

    // Delete order
    @DeleteMapping("/{id}")
    public String deleteOrder(@PathVariable Integer id) {
        return service.deleteOrder(id);
    }

    // Search by customer
    @GetMapping("/customer/{name}")
    public List<FoodOrderEntity> getByCustomer(
            @PathVariable String name) {
        return service.getByCustomer(name);
    }

    // Search by status
    @GetMapping("/status/{status}")
    public List<FoodOrderEntity> getByStatus(
            @PathVariable String status) {
        return service.getByStatus(status);
    }

    // Search by order date
    @GetMapping("/date/{date}")
    public List<FoodOrderEntity> getByDate(
            @PathVariable LocalDate date) {
        return service.getByDate(date);
    }
}