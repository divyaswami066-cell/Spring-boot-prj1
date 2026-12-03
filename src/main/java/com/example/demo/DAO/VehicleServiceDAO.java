
package com.example.demo.DAO;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.example.demo.Model.VehicleServiceEntity;
import com.example.demo.Repository.VehicleServiceRepository;

@Repository
public class VehicleServiceDAO {

    private final VehicleServiceRepository repository;

    public VehicleServiceDAO(VehicleServiceRepository repository) {
        this.repository = repository;
    }

    public VehicleServiceEntity save(VehicleServiceEntity service) {
        return repository.save(service);
    }

    public List<VehicleServiceEntity> findAll() {
        return repository.findAll();
    }

    public VehicleServiceEntity findById(Integer id) {
        return repository.findById(id).orElse(null);
    }

    public void deleteById(Integer id) {
        repository.deleteById(id);
    }

    public List<VehicleServiceEntity> findByVehicleNumber(String number) {
        return repository.findByVehicleNumberIgnoreCase(number);
    }

    public List<VehicleServiceEntity> findByStatus(String status) {
        return repository.findByServiceStatusIgnoreCase(status);
    }

    public List<VehicleServiceEntity> findByCustomer(String name) {
        return repository.findByCustomerNameContainingIgnoreCase(name);
    }
}
