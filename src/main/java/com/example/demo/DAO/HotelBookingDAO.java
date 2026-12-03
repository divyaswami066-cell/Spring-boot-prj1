
package com.example.demo.DAO;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.example.demo.Model.HotelBookingEntity;
import com.example.demo.Repository.HotelBookingRepository;

@Repository
public class HotelBookingDAO {

    private final HotelBookingRepository repository;

    public HotelBookingDAO(HotelBookingRepository repository) {
        this.repository = repository;
    }

    public HotelBookingEntity save(HotelBookingEntity booking) {
        return repository.save(booking);
    }

    public List<HotelBookingEntity> findAll() {
        return repository.findAll();
    }

    public HotelBookingEntity findById(Integer id) {
        return repository.findById(id).orElse(null);
    }

    public void deleteById(Integer id) {
        repository.deleteById(id);
    }

    public List<HotelBookingEntity> findByCustomer(String name) {
        return repository.findByCustomerNameContainingIgnoreCase(name);
    }

    public List<HotelBookingEntity> findByStatus(String status) {
        return repository.findByBookingStatusIgnoreCase(status);
    }

    public List<HotelBookingEntity> findByRoomNumber(Integer roomNumber) {
        return repository.findByRoomNumber(roomNumber);
    }
}
