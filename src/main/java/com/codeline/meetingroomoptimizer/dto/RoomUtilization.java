package com.codeline.meetingroomoptimizer.dto;

import com.codeline.meetingroomoptimizer.model.Room;

public class RoomUtilization {
    private final Room room;
    private final long bookedMinutes;
    private final double utilizationPercent;

    public RoomUtilization(Room room, long bookedMinutes) {
        this.room = room;
        this.bookedMinutes = bookedMinutes;
        this.utilizationPercent = (bookedMinutes / 600.0) * 100;
    }

    public Room getRoom() { return room; }
    public long getBookedMinutes() { return bookedMinutes; }
    public double getUtilizationPercent() { return utilizationPercent; }
}
