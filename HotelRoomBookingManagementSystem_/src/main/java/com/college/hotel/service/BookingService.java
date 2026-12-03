package com.college.hotel.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.college.hotel.dao.BookingDAO;
import com.college.hotel.entity.Booking;

@Service
public class BookingService {

    private final BookingDAO dao;

    public BookingService(BookingDAO dao) {
        this.dao = dao;
    }

    public Booking createBooking(Booking booking) {

        validateBooking(booking);

        if (booking.getBookingStatus() == null ||
                booking.getBookingStatus().isBlank()) {
            booking.setBookingStatus("CONFIRMED");
        }

        validateStatus(booking.getBookingStatus());
        checkRoomAvailability(booking);

        booking.setBookingStatus(booking.getBookingStatus().toUpperCase());

        return dao.save(booking);
    }

    public List<Booking> getAllBookings() {
        return dao.findAll();
    }

    public Booking getBookingById(int id) {

        return dao.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Booking not found with ID: " + id));
    }

    public Booking updateBooking(int id, Booking updatedBooking) {

        Booking existingBooking = getBookingById(id);

        validateBooking(updatedBooking);
        validateStatus(updatedBooking.getBookingStatus());

        updatedBooking.setBookingStatus(
                updatedBooking.getBookingStatus().toUpperCase()
        );

        if (!updatedBooking.getBookingStatus().equals("CANCELLED")) {
            checkRoomAvailability(updatedBooking, id);
        }

        existingBooking.setCustomerName(updatedBooking.getCustomerName());
        existingBooking.setPhoneNumber(updatedBooking.getPhoneNumber());
        existingBooking.setRoomNumber(updatedBooking.getRoomNumber());
        existingBooking.setRoomType(updatedBooking.getRoomType());
        existingBooking.setCheckInDate(updatedBooking.getCheckInDate());
        existingBooking.setCheckOutDate(updatedBooking.getCheckOutDate());
        existingBooking.setNumberOfGuests(updatedBooking.getNumberOfGuests());
        existingBooking.setBookingStatus(updatedBooking.getBookingStatus());

        return dao.save(existingBooking);
    }

    public void deleteBooking(int id) {

        getBookingById(id);
        dao.deleteById(id);
    }

    public List<Booking> getBookingsByCustomer(String name) {
        return dao.findByCustomerName(name);
    }

    public List<Booking> getBookingsByStatus(String status) {

        validateStatus(status);
        return dao.findByStatus(status);
    }

    public List<Booking> getBookingsByRoom(String roomNumber) {
        return dao.findByRoomNumber(roomNumber);
    }

    private void validateBooking(Booking booking) {

        if (booking.getCustomerName() == null ||
                booking.getCustomerName().isBlank()) {
            throw new RuntimeException("Customer name is required");
        }

        if (booking.getPhoneNumber() == null ||
                booking.getPhoneNumber().isBlank()) {
            throw new RuntimeException("Phone number is required");
        }

        if (booking.getRoomNumber() == null ||
                booking.getRoomNumber().isBlank()) {
            throw new RuntimeException("Room number is required");
        }

        if (booking.getCheckInDate() == null ||
                booking.getCheckOutDate() == null) {
            throw new RuntimeException("Check-in and check-out dates are required");
        }

        if (!booking.getCheckOutDate().isAfter(booking.getCheckInDate())) {
            throw new RuntimeException("Check-out date must be after check-in date");
        }

        if (booking.getNumberOfGuests() < 1) {
            throw new RuntimeException("At least one guest is required");
        }
    }

    private void checkRoomAvailability(Booking booking) {
        checkRoomAvailability(booking, 0);
    }

    private void checkRoomAvailability(Booking booking, int bookingId) {

        boolean overlapping = dao.hasOverlappingBooking(
                booking.getRoomNumber(),
                booking.getCheckInDate(),
                booking.getCheckOutDate(),
                bookingId
        );

        if (overlapping) {
            throw new RuntimeException(
                    "Room " + booking.getRoomNumber() +
                    " is already booked for the selected dates"
            );
        }
    }

    private void validateStatus(String status) {

        if (status == null || status.isBlank()) {
            throw new RuntimeException("Booking status is required");
        }

        String value = status.toUpperCase();

        if (!value.equals("CONFIRMED") &&
                !value.equals("CANCELLED")) {
            throw new RuntimeException(
                    "Booking status must be CONFIRMED or CANCELLED"
            );
        }
    }
}