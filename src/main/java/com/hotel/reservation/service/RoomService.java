package com.hotel.reservation.service;

import com.hotel.reservation.entity.Room;
import com.hotel.reservation.exception.ResourceNotFoundException;
import com.hotel.reservation.repository.RoomRepository;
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

    public List<Room> getAvailableRooms() {
        return roomRepository.findByAvailableTrue();
    }

    public Room getRoomByNumber(int roomNumber) {
        return roomRepository.findById(roomNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Room " + roomNumber + " not found"));
    }
}
