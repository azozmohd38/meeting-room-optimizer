package com.codeline.meetingroomoptimizer.service;

import com.codeline.meetingroomoptimizer.model.Room;
import com.codeline.meetingroomoptimizer.repository.RoomRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoomService {
    private final RoomRepository roomRepository;

    public RoomService(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    public List<Room> getAllRooms() {
        return roomRepository.findAll();
    }

    public Room saveRoom(Room room) {
        if (room.getName() == null || room.getName().isBlank()) {
            throw new IllegalArgumentException("Room name is required.");
        }
        if (room.getCapacity() < 1 || room.getFloor() < 1) {
            throw new IllegalArgumentException("Capacity and floor must be at least 1.");
        }
        return roomRepository.save(room);
    }

    public void deleteRoom(Long id) {
        roomRepository.deleteById(id);
    }
}
