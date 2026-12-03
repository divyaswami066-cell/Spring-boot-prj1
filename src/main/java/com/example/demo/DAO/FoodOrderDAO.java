
package com.example.demo.DAO;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.example.demo.Model.FoodOrderEntity;
import com.example.demo.Repository.FoodOrderRepository;

@Repository
public class FoodOrderDAO {

    private final FoodOrderRepository repository;

    public FoodOrderDAO(FoodOrderRepository repository) {
        this.repository = repository;
    }

    public FoodOrderEntity save(FoodOrderEntity order) {
        return repository.save(order);
    }

    public List<FoodOrderEntity> findAll() {
        return repository.findAll();
    }

    public FoodOrderEntity findById(Integer id) {
        return repository.findById(id).orElse(null);
    }

    public void deleteById(Integer id) {
        repository.deleteById(id);
    }

    public List<FoodOrderEntity> findByCustomer(String name) {
        return repository.findByCustomerNameContainingIgnoreCase(name);
    }

    public List<FoodOrderEntity> findByStatus(String status) {
        return repository.findByOrderStatusIgnoreCase(status);
    }

    public List<FoodOrderEntity> findByDate(LocalDate date) {
        return repository.findByOrderDate(date);
    }
}
