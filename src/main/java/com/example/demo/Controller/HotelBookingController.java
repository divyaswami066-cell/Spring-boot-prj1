
package com.example.demo.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.demo.Model.HotelBookingEntity;
import com.example.demo.Service.HotelBookingService;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin(origins = "*")
public class HotelBookingController {

    private final HotelBookingService service;

    public HotelBookingController(HotelBookingService service) {
        this.service = service;
    }

    @PostMapping
    public HotelBookingEntity addBooking(
            @RequestBody HotelBookingEntity booking) {
        return service.addBooking(booking);
    }

    @GetMapping
    public List<HotelBookingEntity> getAllBookings() {
        return service.getAllBookings();
    }

    @GetMapping("/{id}")
    public HotelBookingEntity getBookingById(@PathVariable Integer id) {
        return service.getBookingById(id);
    }

    @PutMapping("/{id}")
    public HotelBookingEntity updateBooking(
            @PathVariable Integer id,
            @RequestBody HotelBookingEntity booking) {
        return service.updateBooking(id, booking);
    }

    @DeleteMapping("/{id}")
    public String deleteBooking(@PathVariable Integer id) {
        return service.deleteBooking(id);
    }

    @PutMapping("/{id}/cancel")
    public String cancelBooking(@PathVariable Integer id) {
        return service.cancelBooking(id);
    }

    @GetMapping("/customer/{name}")
    public List<HotelBookingEntity> getByCustomer(
            @PathVariable String name) {
        return service.getByCustomer(name);
    }

    @GetMapping("/status/{status}")
    public List<HotelBookingEntity> getByStatus(
            @PathVariable String status) {
        return service.getByStatus(status);
    }

    @GetMapping("/room/{roomNumber}")
    public List<HotelBookingEntity> getByRoomNumber(
            @PathVariable Integer roomNumber) {
        return service.getByRoomNumber(roomNumber);
    }
}
