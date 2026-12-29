package com.hotel.reservation.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.time.LocalDate;

/**
 * Your original Reservation class held a Room object reference directly.
 * Here that becomes a real foreign-key relationship (@ManyToOne) —
 * many reservations can point to one room, and Hibernate manages the
 * join for you instead of you writing "room.getRoomNumber()" into a
 * comma-separated text line (old toFileString()).
 */
@Entity
@Table(name = "reservations")
public class Reservation {

    public enum Status {
        CONFIRMED,
        CANCELLED
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String bookingId; // e.g. "BK-1001", kept for a human-friendly lookup key

    private String guestName;

    @ManyToOne
    @JoinColumn(name = "room_number")
    private Room room;

    private LocalDate checkIn;
    private LocalDate checkOut;
    private int nights;
    private double totalAmount;
    private String paymentMethod;

    @Enumerated(EnumType.STRING)
    private Status status;

    protected Reservation() {
    }

    public Reservation(String bookingId, String guestName, Room room,
                        LocalDate checkIn, LocalDate checkOut, int nights,
                        String paymentMethod) {
        this.bookingId = bookingId;
        this.guestName = guestName;
        this.room = room;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.nights = nights;
        this.totalAmount = room.getPrice() * nights; // same calculation as your original code
        this.paymentMethod = paymentMethod;
        this.status = Status.CONFIRMED;
    }

    public Long getId() {
        return id;
    }

    public String getBookingId() {
        return bookingId;
    }

    public String getGuestName() {
        return guestName;
    }

    public Room getRoom() {
        return room;
    }

    public LocalDate getCheckIn() {
        return checkIn;
    }

    public LocalDate getCheckOut() {
        return checkOut;
    }

    public int getNights() {
        return nights;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }
}
