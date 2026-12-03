package com.college.hotel.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.college.hotel.entity.Booking;

public interface BookingRepository extends JpaRepository<Booking, Integer> {

    List<Booking> findByCustomerNameContainingIgnoreCase(String customerName);

    List<Booking> findByBookingStatusIgnoreCase(String bookingStatus);

    List<Booking> findByRoomNumber(String roomNumber);

    @Query("""
        SELECT COUNT(b) > 0 FROM Booking b
        WHERE b.roomNumber = :roomNumber
        AND b.bookingStatus <> 'CANCELLED'
        AND b.checkInDate < :checkOutDate
        AND b.checkOutDate > :checkInDate
        AND b.id <> :bookingId
    """)
    boolean hasOverlappingBooking(
            @Param("roomNumber") String roomNumber,
            @Param("checkInDate") LocalDate checkInDate,
            @Param("checkOutDate") LocalDate checkOutDate,
            @Param("bookingId") int bookingId
    );
}