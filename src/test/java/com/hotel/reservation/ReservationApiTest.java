package com.hotel.reservation;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

@SpringBootTest(properties = {
        "spring.datasource.url=jdbc:h2:mem:testdb",
        "spring.datasource.driver-class-name=org.h2.Driver",
        "spring.datasource.username=sa",
        "spring.datasource.password=",
        "spring.jpa.hibernate.ddl-auto=create-drop"
})
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
class ReservationApiTest {

    @Autowired
    private MockMvc mvc;

    private ResultActions book(String guest, int room, String method, String detail) throws Exception {
        LocalDate checkIn = LocalDate.now().plusDays(1);
        String json = """
                {"guestName":"%s","roomNumber":%d,"checkIn":"%s","checkOut":"%s",
                 "nights":2,"paymentMethod":"%s","paymentDetail":"%s"}
                """.formatted(guest, room, checkIn, checkIn.plusDays(2), method, detail);
        return mvc.perform(post("/api/reservations")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json));
    }

    @Test
    void booksRoomAndCalculatesTotal() throws Exception {
        book("Sabiya", 101, "UPI", "sabiya@upi")
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.totalAmount").value(4000.0))
                .andExpect(jsonPath("$.status").value("CONFIRMED"));
    }

    @Test
    void rejectsDoubleBooking() throws Exception {
        book("Sabiya", 101, "CASH", "").andExpect(status().isCreated());
        book("Ravi", 101, "CASH", "").andExpect(status().isConflict());
    }

    @Test
    void cancellationFreesTheRoom() throws Exception {
        book("Sabiya", 101, "CASH", "").andExpect(status().isCreated());
        mvc.perform(delete("/api/reservations/BK-1001")).andExpect(status().isNoContent());
        book("Ravi", 101, "CASH", "").andExpect(status().isCreated());
    }

    @Test
    void failedPaymentDoesNotBlockTheRoom() throws Exception {
        book("Sabiya", 101, "UPI", "wrong-id").andExpect(status().isPaymentRequired());
        book("Sabiya", 101, "CASH", "").andExpect(status().isCreated());
    }

    @Test
    void unknownRoomReturnsNotFound() throws Exception {
        book("Sabiya", 999, "CASH", "").andExpect(status().isNotFound());
    }

    @Test
    void blankGuestNameIsRejected() throws Exception {
        book("", 101, "CASH", "").andExpect(status().isBadRequest());
    }
}