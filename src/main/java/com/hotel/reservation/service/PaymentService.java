package com.hotel.reservation.service;

import com.hotel.reservation.exception.PaymentFailedException;
import org.springframework.stereotype.Service;

/**
 * Same validation rules as your original Payment.java, minus the
 * Scanner/System.out console interaction — an API can't prompt a
 * terminal for input, so the payment method + detail now arrive in
 * the request body instead (see BookingRequest).
 */
@Service
public class PaymentService {

    public void validate(String paymentMethod, String paymentDetail) {
        String method = paymentMethod == null ? "" : paymentMethod.trim().toUpperCase();

        switch (method) {
            case "CREDIT_CARD":
            case "DEBIT_CARD":
                if (paymentDetail == null || paymentDetail.length() != 16) {
                    throw new PaymentFailedException("Card number must be 16 digits");
                }
                break;

            case "UPI":
                if (paymentDetail == null || !paymentDetail.contains("@")) {
                    throw new PaymentFailedException("Invalid UPI ID");
                }
                break;

            case "CASH":
                // no extra detail required
                break;

            default:
                throw new PaymentFailedException(
                        "Unsupported payment method: " + paymentMethod +
                        " (use CREDIT_CARD, DEBIT_CARD, UPI, or CASH)");
        }
    }
}
