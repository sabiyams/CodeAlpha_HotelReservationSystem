package com.hotel.reservation.repository;

import com.hotel.reservation.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Spring Data JPA generates the implementation of this interface at
 * runtime. No more looping through an ArrayList<Room> to find a room
 * (old Hotel.findRoom()) — that's now a SQL query Spring writes for you
 * just from the method name.
 */
public interface RoomRepository extends JpaRepository<Room, Integer> {

    List<Room> findByAvailableTrue();
}
