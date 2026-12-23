package com.codeline.meetingroomoptimizer.service;

import com.codeline.meetingroomoptimizer.dto.BookingRequest;
import com.codeline.meetingroomoptimizer.dto.BookingResult;
import com.codeline.meetingroomoptimizer.dto.RoomUtilization;
import com.codeline.meetingroomoptimizer.model.Booking;
import com.codeline.meetingroomoptimizer.model.Room;
import com.codeline.meetingroomoptimizer.repository.BookingRepository;
import com.codeline.meetingroomoptimizer.repository.RoomRepository;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class BookingService {
    private static final LocalTime WORKING_START = LocalTime.of(8, 0);
    private static final LocalTime WORKING_END = LocalTime.of(18, 0);

    private final BookingRepository bookingRepository;
    private final RoomRepository roomRepository;

    public BookingService(BookingRepository bookingRepository, RoomRepository roomRepository) {
        this.bookingRepository = bookingRepository;
        this.roomRepository = roomRepository;
    }

    public BookingResult createBestFitBooking(BookingRequest request) {
        String validationMessage = validateRequest(request);
        if (validationMessage != null) {
            return BookingResult.failure(validationMessage);
        }

        Optional<Room> room = suggestBestFitRoom(request);
        if (room.isEmpty()) {
            return BookingResult.failure("No available room matches this request at this time.");
        }

        Booking booking = new Booking();
        booking.setTitle(request.getTitle().trim());
        booking.setOrganizer(request.getOrganizer().trim());
        booking.setAttendees(request.getAttendees());
        booking.setBookingDate(request.getBookingDate());
        booking.setStartTime(request.getStartTime());
        booking.setEndTime(request.getEndTime());
        booking.setRequiredProjector(request.isRequiredProjector());
        booking.setRequiredVideoConference(request.isRequiredVideoConference());
        booking.setRoom(room.get());
        return BookingResult.success(bookingRepository.save(booking));
    }

    public Optional<Room> suggestBestFitRoom(BookingRequest request) {
        Room bestRoom = null;

        for (Room room : roomRepository.findAll()) {
            boolean capacityIsEnough = room.getCapacity() >= request.getAttendees();
            boolean projectorIsAvailable = !request.isRequiredProjector() || room.isHasProjector();
            boolean videoIsAvailable = !request.isRequiredVideoConference() || room.isHasVideoConference();

            if (capacityIsEnough && projectorIsAvailable && videoIsAvailable
                    && isRoomAvailable(room, request.getBookingDate(), request.getStartTime(), request.getEndTime())) {
                if (bestRoom == null || room.getCapacity() < bestRoom.getCapacity()) {
                    bestRoom = room;
                }
            }
        }
        return Optional.ofNullable(bestRoom);
    }

    public boolean isRoomAvailable(Room room, LocalDate date, LocalTime newStart, LocalTime newEnd) {
        return bookingRepository.findByRoomIdAndBookingDate(room.getId(), date).stream()
                .noneMatch(existing -> timesOverlap(newStart, newEnd, existing.getStartTime(), existing.getEndTime()));
    }

    public boolean timesOverlap(LocalTime newStart, LocalTime newEnd, LocalTime existingStart, LocalTime existingEnd) {
        return newStart.isBefore(existingEnd) && newEnd.isAfter(existingStart);
    }

    public List<Booking> getAllBookings() {
        return bookingRepository.findAllByOrderByBookingDateDescStartTimeAsc();
    }

    public List<Booking> getTodayBookings() {
        return bookingRepository.findByBookingDateOrderByStartTimeAsc(LocalDate.now());
    }

    public List<RoomUtilization> getTodayUtilization() {
        LocalDate today = LocalDate.now();
        List<RoomUtilization> result = new ArrayList<>();
        for (Room room : roomRepository.findAll()) {
            long minutes = bookingRepository.findByRoomIdAndBookingDate(room.getId(), today).stream()
                    .mapToLong(booking -> Duration.between(booking.getStartTime(), booking.getEndTime()).toMinutes())
                    .sum();
            result.add(new RoomUtilization(room, minutes));
        }
        return result;
    }

    public void cancelBooking(Long id) {
        bookingRepository.deleteById(id);
    }

    private String validateRequest(BookingRequest request) {
        if (request.getTitle() == null || request.getTitle().isBlank() || request.getOrganizer() == null || request.getOrganizer().isBlank()) {
            return "Title and organizer are required.";
        }
        if (request.getAttendees() < 1) {
            return "Attendees must be at least 1.";
        }
        if (request.getBookingDate() == null || request.getStartTime() == null || request.getEndTime() == null) {
            return "Date, start time, and end time are required.";
        }
        if (request.getStartTime().isBefore(WORKING_START) || request.getEndTime().isAfter(WORKING_END)) {
            return "Bookings are allowed only from 08:00 to 18:00.";
        }
        if (!request.getEndTime().isAfter(request.getStartTime())) {
            return "End time must be after start time.";
        }
        long minutes = Duration.between(request.getStartTime(), request.getEndTime()).toMinutes();
        if (minutes < 15 || minutes > 240) {
            return "Booking duration must be between 15 minutes and 4 hours.";
        }
        return null;
    }

}
