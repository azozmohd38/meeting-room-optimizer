package com.codeline.meetingroomoptimizer.model;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String organizer;
    private int attendees;
    private LocalDate bookingDate;
    private LocalTime startTime;
    private LocalTime endTime;
    private boolean requiredProjector;
    private boolean requiredVideoConference;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "room_id", nullable = false)
    private Room room;

    public Booking() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getOrganizer() { return organizer; }
    public void setOrganizer(String organizer) { this.organizer = organizer; }
    public int getAttendees() { return attendees; }
    public void setAttendees(int attendees) { this.attendees = attendees; }
    public LocalDate getBookingDate() { return bookingDate; }
    public void setBookingDate(LocalDate bookingDate) { this.bookingDate = bookingDate; }
    public LocalTime getStartTime() { return startTime; }
    public void setStartTime(LocalTime startTime) { this.startTime = startTime; }
    public LocalTime getEndTime() { return endTime; }
    public void setEndTime(LocalTime endTime) { this.endTime = endTime; }
    public boolean isRequiredProjector() { return requiredProjector; }
    public void setRequiredProjector(boolean requiredProjector) { this.requiredProjector = requiredProjector; }
    public boolean isRequiredVideoConference() { return requiredVideoConference; }
    public void setRequiredVideoConference(boolean requiredVideoConference) { this.requiredVideoConference = requiredVideoConference; }
    public Room getRoom() { return room; }
    public void setRoom(Room room) { this.room = room; }
}
