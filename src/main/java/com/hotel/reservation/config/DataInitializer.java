package com.hotel.reservation.config;

import com.hotel.reservation.entity.Room;
import com.hotel.reservation.repository.RoomRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * Runs once on startup. Same room list your Hotel() constructor used to
 * hard-code — seeded into the database instead of an in-memory ArrayList,
 * and only if the table is empty (so restarting the app doesn't duplicate rooms).
 */
@Component
public class DataInitializer implements CommandLineRunner {

    private final RoomRepository roomRepository;

    public DataInitializer(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    @Override
    public void run(String... args) {
        if (roomRepository.count() > 0) {
            return;
        }

        roomRepository.save(new Room(101, "Standard", 2000));
        roomRepository.save(new Room(102, "Standard", 2000));
        roomRepository.save(new Room(103, "Standard", 2000));

        roomRepository.save(new Room(201, "Deluxe", 4500));
        roomRepository.save(new Room(202, "Deluxe", 4500));
        roomRepository.save(new Room(203, "Deluxe", 4500));

        roomRepository.save(new Room(301, "Suite", 9000));
        roomRepository.save(new Room(302, "Suite", 9000));
    }
}
