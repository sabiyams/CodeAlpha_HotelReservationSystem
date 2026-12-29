package com.hotel.reservation.dto;

import com.hotel.reservation.entity.Reservation;

import java.time.LocalDate;

/**
 * What the API sends back. Building this from the entity (see
 * ReservationService.toResponse()) means changing your database schema
 * later doesn't automatically change — or break — what clients receive.
 */
public class BookingResponse {

    private String bookingId;
    private String guestName;
    private int roomNumber;
    private String roomType;
    private LocalDate checkIn;
    private LocalDate checkOut;
    private int nights;
    private double totalAmount;
    private String paymentMethod;
    private String status;

    public BookingResponse(Reservation reservation) {
        this.bookingId = reservation.getBookingId();
        this.guestName = reservation.getGuestName();
        this.roomNumber = reservation.getRoom().getRoomNumber();
        this.roomType = reservation.getRoom().getRoomType();
        this.checkIn = reservation.getCheckIn();
        this.checkOut = reservation.getCheckOut();
        this.nights = reservation.getNights();
        this.totalAmount = reservation.getTotalAmount();
        this.paymentMethod = reservation.getPaymentMethod();
        this.status = reservation.getStatus().name();
    }

    public String getBookingId() {
        return bookingId;
    }

    public String getGuestName() {
        return guestName;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public String getRoomType() {
        return roomType;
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

    public String getStatus() {
        return status;
    }
}
