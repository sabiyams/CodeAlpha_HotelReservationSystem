package com.hotel.reservation.exception;

/** Thrown when a room or booking ID looked up doesn't exist. Maps to HTTP 404. */
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
