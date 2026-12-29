package com.hotel.reservation.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

/**
 * What a client sends in the POST /api/reservations body.
 * Bean Validation replaces the manual "if (input.matches(...))" checks
 * that used to live in your Main.java Scanner loop — Spring rejects a
 * bad request automatically, before your service code ever runs.
 */
public class BookingRequest {

    @NotBlank(message = "guestName is required")
    private String guestName;

    @NotNull(message = "roomNumber is required")
    private Integer roomNumber;

    @NotNull(message = "checkIn is required (format: yyyy-MM-dd)")
    private LocalDate checkIn;

    @NotNull(message = "checkOut is required (format: yyyy-MM-dd)")
    @Future(message = "checkOut must be a future date")
    private LocalDate checkOut;

    @Min(value = 1, message = "nights must be at least 1")
    private int nights;

    @NotBlank(message = "paymentMethod is required (CREDIT_CARD, DEBIT_CARD, UPI, or CASH)")
    private String paymentMethod;

    // Only required for CREDIT_CARD / DEBIT_CARD (16 digits) or UPI (contains '@').
    // Not validated with @NotBlank since CASH doesn't need it.
    private String paymentDetail;

    public String getGuestName() {
        return guestName;
    }

    public void setGuestName(String guestName) {
        this.guestName = guestName;
    }

    public Integer getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(Integer roomNumber) {
        this.roomNumber = roomNumber;
    }

    public LocalDate getCheckIn() {
        return checkIn;
    }

    public void setCheckIn(LocalDate checkIn) {
        this.checkIn = checkIn;
    }

    public LocalDate getCheckOut() {
        return checkOut;
    }

    public void setCheckOut(LocalDate checkOut) {
        this.checkOut = checkOut;
    }

    public int getNights() {
        return nights;
    }

    public void setNights(int nights) {
        this.nights = nights;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getPaymentDetail() {
        return paymentDetail;
    }

    public void setPaymentDetail(String paymentDetail) {
        this.paymentDetail = paymentDetail;
    }
}
