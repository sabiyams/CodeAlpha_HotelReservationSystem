package com.hotel.reservation.exception;

/** Thrown when payment validation fails (bad card number, malformed UPI ID, etc). Maps to HTTP 402. */
public class PaymentFailedException extends RuntimeException {
    public PaymentFailedException(String message) {
        super(message);
    }
}
