package com.codeline.meetingroomoptimizer.dto;

import com.codeline.meetingroomoptimizer.model.Booking;
public class BookingResult {
    private final boolean success;
    private final String message;
    private final Booking booking;

    private BookingResult(boolean success, String message, Booking booking) {
        this.success = success;
        this.message = message;
        this.booking = booking;
    }

    public static BookingResult success(Booking booking) {
        return new BookingResult(true, "Booking confirmed in room " + booking.getRoom().getName() + ".", booking);
    }

    public static BookingResult failure(String message) {
        return new BookingResult(false, message, null);
    }

    public boolean isSuccess() { return success; }
    public String getMessage() { return message; }
    public Booking getBooking() { return booking; }
}
