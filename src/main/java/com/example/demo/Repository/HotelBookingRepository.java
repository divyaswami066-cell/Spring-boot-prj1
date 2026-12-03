
package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.Model.HotelBookingEntity;

public interface HotelBookingRepository
        extends JpaRepository<HotelBookingEntity, Integer> {

    List<HotelBookingEntity> findByCustomerNameContainingIgnoreCase(
            String customerName);

    List<HotelBookingEntity> findByBookingStatusIgnoreCase(
            String bookingStatus);

    List<HotelBookingEntity> findByRoomNumber(Integer roomNumber);
}
