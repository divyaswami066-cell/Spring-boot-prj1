
package com.example.demo.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.DAO.HotelBookingDAO;
import com.example.demo.Model.HotelBookingEntity;

@Service
public class HotelBookingService {

    private final HotelBookingDAO dao;

    private static final Set<String> STATUSES =
            Set.of("BOOKED", "CANCELLED");

    public HotelBookingService(HotelBookingDAO dao) {
        this.dao = dao;
    }

    public HotelBookingEntity addBooking(HotelBookingEntity booking) {
        validateBooking(booking);
        validateStatus(booking.getBookingStatus());

        if (booking.getBookingStatus() == null
                || booking.getBookingStatus().isBlank()) {
            booking.setBookingStatus("BOOKED");
        }

        booking.setBookingStatus(
                booking.getBookingStatus().toUpperCase());

        checkRoomAvailability(booking, null);

        booking.setId(null);
        return dao.save(booking);
    }

    public List<HotelBookingEntity> getAllBookings() {
        return dao.findAll();
    }

    public HotelBookingEntity getBookingById(Integer id) {
        HotelBookingEntity booking = dao.findById(id);

        if (booking == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Booking not found");
        }

        return booking;
    }

    public HotelBookingEntity updateBooking(
            Integer id, HotelBookingEntity newBooking) {

        HotelBookingEntity existing = getBookingById(id);

        validateBooking(newBooking);

        if (newBooking.getBookingStatus() == null
                || newBooking.getBookingStatus().isBlank()) {
            newBooking.setBookingStatus("BOOKED");
        }

        validateStatus(newBooking.getBookingStatus());

        newBooking.setBookingStatus(
                newBooking.getBookingStatus().toUpperCase());

        checkRoomAvailability(newBooking, id);

        existing.setCustomerName(newBooking.getCustomerName());
        existing.setPhoneNumber(newBooking.getPhoneNumber());
        existing.setRoomNumber(newBooking.getRoomNumber());
        existing.setRoomType(newBooking.getRoomType());
        existing.setCheckInDate(newBooking.getCheckInDate());
        existing.setCheckOutDate(newBooking.getCheckOutDate());
        existing.setNumberOfGuests(newBooking.getNumberOfGuests());
        existing.setBookingStatus(newBooking.getBookingStatus());

        return dao.save(existing);
    }

    public String cancelBooking(Integer id) {
        HotelBookingEntity booking = getBookingById(id);
        booking.setBookingStatus("CANCELLED");
        dao.save(booking);
        return "Booking cancelled successfully";
    }

    public String deleteBooking(Integer id) {
        getBookingById(id);
        dao.deleteById(id);
        return "Booking deleted successfully";
    }

    public List<HotelBookingEntity> getByCustomer(String name) {
        return dao.findByCustomer(name);
    }

    public List<HotelBookingEntity> getByStatus(String status) {
        validateStatus(status);
        return dao.findByStatus(status.toUpperCase());
    }

    public List<HotelBookingEntity> getByRoomNumber(Integer roomNumber) {
        return dao.findByRoomNumber(roomNumber);
    }

    private void validateBooking(HotelBookingEntity booking) {
        if (booking == null
                || booking.getCustomerName() == null
                || booking.getCustomerName().isBlank()
                || booking.getPhoneNumber() == null
                || booking.getPhoneNumber().isBlank()
                || booking.getRoomNumber() == null
                || booking.getRoomType() == null
                || booking.getRoomType().isBlank()
                || booking.getCheckInDate() == null
                || booking.getCheckOutDate() == null
                || booking.getNumberOfGuests() == null) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "All booking fields are required");
        }

        if (booking.getRoomNumber() <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Room number must be positive");
        }

        if (booking.getNumberOfGuests() <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Number of guests must be positive");
        }

        if (!booking.getCheckOutDate().isAfter(
                booking.getCheckInDate())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Check-out date must be after check-in date");
        }
    }

    private void validateStatus(String status) {
        if (status != null && !status.isBlank()
                && !STATUSES.contains(status.toUpperCase())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Status must be BOOKED or CANCELLED");
        }
    }

    private void checkRoomAvailability(
            HotelBookingEntity booking, Integer excludeId) {

        if ("CANCELLED".equalsIgnoreCase(booking.getBookingStatus())) {
            return;
        }

        List<HotelBookingEntity> roomBookings =
                dao.findByRoomNumber(booking.getRoomNumber());

        LocalDate newCheckIn = booking.getCheckInDate();
        LocalDate newCheckOut = booking.getCheckOutDate();

        for (HotelBookingEntity other : roomBookings) {

            if (excludeId != null && other.getId().equals(excludeId)) {
                continue;
            }

            if ("CANCELLED".equalsIgnoreCase(other.getBookingStatus())) {
                continue;
            }

            boolean datesOverlap =
                    newCheckIn.isBefore(other.getCheckOutDate())
                    && newCheckOut.isAfter(other.getCheckInDate());

            if (datesOverlap) {
                throw new ResponseStatusException(
                        HttpStatus.CONFLICT,
                        "Room is already booked for these dates");
            }
        }
    }
}
