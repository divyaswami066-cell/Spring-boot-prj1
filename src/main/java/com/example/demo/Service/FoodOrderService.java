package com.example.demo.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.DAO.FoodOrderDAO;
import com.example.demo.Model.FoodOrderEntity;

@Service
public class FoodOrderService {

    private final FoodOrderDAO dao;

    private static final Set<String> STATUSES = Set.of(
            "PENDING", "PREPARING", "DELIVERED", "CANCELLED");

    public FoodOrderService(FoodOrderDAO dao) {
        this.dao = dao;
    }

    public FoodOrderEntity addOrder(FoodOrderEntity order) {
        validateOrder(order);

        if (order.getOrderStatus() == null
                || order.getOrderStatus().isBlank()) {
            order.setOrderStatus("PENDING");
        }

        validateStatus(order.getOrderStatus());
        order.setOrderStatus(order.getOrderStatus().toUpperCase());

        order.setId(null);
        order.setTotalAmount(
                order.getQuantity() * order.getPrice());

        return dao.save(order);
    }

    public List<FoodOrderEntity> getAllOrders() {
        return dao.findAll();
    }

    public FoodOrderEntity getOrderById(Integer id) {
        FoodOrderEntity order = dao.findById(id);

        if (order == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Order not found");
        }

        return order;
    }

    public FoodOrderEntity updateOrder(
            Integer id, FoodOrderEntity newOrder) {

        FoodOrderEntity existing = getOrderById(id);
        validateOrder(newOrder);

        if (newOrder.getOrderStatus() == null
                || newOrder.getOrderStatus().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Order status is required");
        }

        validateStatus(newOrder.getOrderStatus());

        existing.setCustomerName(newOrder.getCustomerName());
        existing.setPhoneNumber(newOrder.getPhoneNumber());
        existing.setFoodName(newOrder.getFoodName());
        existing.setQuantity(newOrder.getQuantity());
        existing.setPrice(newOrder.getPrice());
        existing.setTotalAmount(
                newOrder.getQuantity() * newOrder.getPrice());
        existing.setOrderStatus(
                newOrder.getOrderStatus().toUpperCase());
        existing.setOrderDate(newOrder.getOrderDate());

        return dao.save(existing);
    }

    public String deleteOrder(Integer id) {
        getOrderById(id);
        dao.deleteById(id);
        return "Order deleted successfully";
    }

    public List<FoodOrderEntity> getByCustomer(String name) {
        return dao.findByCustomer(name);
    }

    public List<FoodOrderEntity> getByStatus(String status) {
        validateStatus(status);
        return dao.findByStatus(status.toUpperCase());
    }

    public List<FoodOrderEntity> getByDate(LocalDate date) {
        return dao.findByDate(date);
    }

    private void validateOrder(FoodOrderEntity order) {
        if (order == null
                || order.getCustomerName() == null
                || order.getCustomerName().isBlank()
                || order.getPhoneNumber() == null
                || order.getPhoneNumber().isBlank()
                || order.getFoodName() == null
                || order.getFoodName().isBlank()) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Customer name, phone number and food name are required");
        }

        if (order.getQuantity() == null || order.getQuantity() <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Quantity must be greater than zero");
        }

        if (order.getPrice() == null
                || !Double.isFinite(order.getPrice())
                || order.getPrice() <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Price must be greater than zero");
        }
    }

    private void validateStatus(String status) {
        if (status == null
                || !STATUSES.contains(status.toUpperCase())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Status must be PENDING, PREPARING, DELIVERED or CANCELLED");
        }
    }
}