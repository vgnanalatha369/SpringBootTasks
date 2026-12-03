package com.college.hotel.dao;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.college.hotel.entity.Booking;
import com.college.hotel.repository.BookingRepository;

@Repository
public class BookingDAO {

    private final BookingRepository repository;

    public BookingDAO(BookingRepository repository) {
        this.repository = repository;
    }

    public Booking save(Booking booking) {
        return repository.save(booking);
    }

    public List<Booking> findAll() {
        return repository.findAll();
    }

    public Optional<Booking> findById(int id) {
        return repository.findById(id);
    }

    public void deleteById(int id) {
        repository.deleteById(id);
    }

    public List<Booking> findByCustomerName(String name) {
        return repository.findByCustomerNameContainingIgnoreCase(name);
    }

    public List<Booking> findByStatus(String status) {
        return repository.findByBookingStatusIgnoreCase(status);
    }

    public List<Booking> findByRoomNumber(String roomNumber) {
        return repository.findByRoomNumber(roomNumber);
    }

    public boolean hasOverlappingBooking(
            String roomNumber,
            LocalDate checkInDate,
            LocalDate checkOutDate,
            int bookingId) {

        return repository.hasOverlappingBooking(
                roomNumber, checkInDate, checkOutDate, bookingId
        );
    }
}