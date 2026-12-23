package com.codeline.meetingroomoptimizer.repository;

import com.codeline.meetingroomoptimizer.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByBookingDateOrderByStartTimeAsc(LocalDate bookingDate);
    List<Booking> findByRoomIdAndBookingDate(Long roomId, LocalDate bookingDate);
    List<Booking> findAllByOrderByBookingDateDescStartTimeAsc();
}
