package com.hotel.reservation.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Maps directly to your original Room class, but roomNumber is now
 * the primary key of a real database table instead of a field
 * checked by looping through an ArrayList (see old Hotel.findRoom()).
 */
@Entity
@Table(name = "rooms")
public class Room {

    @Id
    private Integer roomNumber;

    private String roomType;   // Standard, Deluxe, Suite
    private double price;      // price per night
    private boolean available;

    protected Room() {
        // required no-arg constructor for JPA/Hibernate
    }

    public Room(Integer roomNumber, String roomType, double price) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.price = price;
        this.available = true;
    }

    public Integer getRoomNumber() {
        return roomNumber;
    }

    public String getRoomType() {
        return roomType;
    }

    public double getPrice() {
        return price;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}
