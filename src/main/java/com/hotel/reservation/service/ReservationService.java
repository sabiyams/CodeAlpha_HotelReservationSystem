package com.hotel.reservation.service;

import com.hotel.reservation.dto.BookingRequest;
import com.hotel.reservation.dto.BookingResponse;
import com.hotel.reservation.entity.Reservation;
import com.hotel.reservation.entity.Room;
import com.hotel.reservation.exception.ResourceNotFoundException;
import com.hotel.reservation.exception.RoomNotAvailableException;
import com.hotel.reservation.repository.ReservationRepository;
import com.hotel.reservation.repository.RoomRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Service
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final RoomRepository roomRepository;
    private final PaymentService paymentService;

    // Starts where your original bookingCounter did. In a multi-instance
    // production deployment you'd generate this from a DB sequence instead,
    // but for a single-instance learning project this mirrors your logic.
    private final AtomicLong bookingCounter = new AtomicLong(1001);

    public ReservationService(ReservationRepository reservationRepository,
                               RoomRepository roomRepository,
                               PaymentService paymentService) {
        this.reservationRepository = reservationRepository;
        this.roomRepository = roomRepository;
        this.paymentService = paymentService;
    }

    /**
     * Combines what bookRoom() did in Hotel.java with what processPayment()
     * did in Payment.java, but as one transactional operation: if anything
     * fails partway through, nothing is saved (no more "payment succeeded
     * but the room save failed" type bugs).
     */
    @Transactional
    public BookingResponse bookRoom(BookingRequest request) {
        Room room = roomRepository.findById(request.getRoomNumber())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Room " + request.getRoomNumber() + " not found"));

        if (!room.isAvailable()) {
            throw new RoomNotAvailableException(
                    "Room " + room.getRoomNumber() + " is already booked");
        }

        // validate payment before committing the booking
        paymentService.validate(request.getPaymentMethod(), request.getPaymentDetail());

        String bookingId = "BK-" + bookingCounter.getAndIncrement();

        Reservation reservation = new Reservation(
                bookingId,
                request.getGuestName(),
                room,
                request.getCheckIn(),
                request.getCheckOut(),
                request.getNights(),
                request.getPaymentMethod().toUpperCase()
        );

        room.setAvailable(false);
        roomRepository.save(room);
        reservationRepository.save(reservation);

        return new BookingResponse(reservation);
    }

    @Transactional
    public void cancelReservation(String bookingId) {
        Reservation reservation = reservationRepository.findByBookingId(bookingId)
                .orElseThrow(() -> new ResourceNotFoundException("Booking " + bookingId + " not found"));

        reservation.setStatus(Reservation.Status.CANCELLED);
        reservationRepository.save(reservation);

        Room room = reservation.getRoom();
        room.setAvailable(true);
        roomRepository.save(room);
    }

    public List<BookingResponse> getBookingsByGuest(String guestName) {
        return reservationRepository.findByGuestNameIgnoreCase(guestName)
                .stream()
                .map(BookingResponse::new)
                .collect(Collectors.toList());
    }

    public List<BookingResponse> getAllBookings() {
        return reservationRepository.findAll()
                .stream()
                .map(BookingResponse::new)
                .collect(Collectors.toList());
    }
}
