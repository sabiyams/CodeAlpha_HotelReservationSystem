package com.hotel.reservation.controller;

import com.hotel.reservation.dto.BookingRequest;
import com.hotel.reservation.dto.BookingResponse;
import com.hotel.reservation.service.ReservationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {

    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    // POST /api/reservations  -> replaces Hotel.bookRoom() + Payment.processPayment()
    @PostMapping
    public ResponseEntity<BookingResponse> book(@Valid @RequestBody BookingRequest request) {
        BookingResponse response = reservationService.bookRoom(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // DELETE /api/reservations/{bookingId}  -> replaces Hotel.cancelReservation()
    @DeleteMapping("/{bookingId}")
    public ResponseEntity<Void> cancel(@PathVariable String bookingId) {
        reservationService.cancelReservation(bookingId);
        return ResponseEntity.noContent().build();
    }

    // GET /api/reservations/guest/{guestName}  -> replaces Hotel.viewMyBookings()
    @GetMapping("/guest/{guestName}")
    public List<BookingResponse> getByGuest(@PathVariable String guestName) {
        return reservationService.getBookingsByGuest(guestName);
    }

    // GET /api/reservations
    @GetMapping
    public List<BookingResponse> getAll() {
        return reservationService.getAllBookings();
    }
}
