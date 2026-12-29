package com.hotel.reservation.exception;

/** Thrown when trying to book a room that's already reserved. Maps to HTTP 409 Conflict. */
public class RoomNotAvailableException extends RuntimeException {
    public RoomNotAvailableException(String message) {
        super(message);
    }
}
