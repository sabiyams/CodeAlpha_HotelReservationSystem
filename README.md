# Hotel Reservation System — Spring Boot REST API

This is your original core-Java Hotel Reservation System, rebuilt as a
layered Spring Boot REST API with a real database instead of a flat text
file. Same business rules, production-shaped architecture.

## What changed and why

| Old (console app) | New (REST API) | Why it matters |
|---|---|---|
| `Main.java` Scanner menu loop | `ReservationController` / `RoomController` | An API is called over HTTP by any client (Postman, a frontend, another service) instead of typed into a terminal |
| `Hotel.java` (rooms + reservations + file I/O all in one class) | `RoomService` + `ReservationService` + `RoomRepository` + `ReservationRepository` | Each class has one job — data access, business logic, or booking rules — which is what "layered architecture" means in interviews |
| `ArrayList<Room>`, `ArrayList<Reservation>` | JPA entities (`Room`, `Reservation`) backed by a real database (MySQL/H2) | Real persistence, real querying, no manual parsing of comma-separated lines |
| `FileWriter` / `BufferedReader` + `bookings.txt` | Spring Data JPA repositories | Hibernate generates the SQL for you; no manual file parsing or corruption risk |
| Manual `if` checks on user input | `@Valid` + Bean Validation annotations on `BookingRequest` | Bad requests are rejected automatically with a clear error, before your logic runs |
| `System.out.println("❌ ...")` | Custom exceptions + `GlobalExceptionHandler` | Clients get proper HTTP status codes (404, 409, 402) and structured JSON errors |
| `Payment.java` (Scanner-based console prompts) | `PaymentService.validate()` | Same validation rules (16-digit card, `@` in UPI ID), but payment info now comes in the request body since an API can't prompt a terminal |
| Auto `bookingCounter` int | `AtomicLong` counter in `ReservationService` | Same idea, thread-safe for concurrent requests |

## Project structure

```
hotel-reservation-api/
├── pom.xml
└── src/main/java/com/hotel/reservation/
    ├── HotelReservationApplication.java
    ├── entity/          Room.java, Reservation.java        (database tables)
    ├── repository/       RoomRepository.java, ReservationRepository.java
    ├── service/          RoomService.java, ReservationService.java, PaymentService.java
    ├── controller/        RoomController.java, ReservationController.java   (HTTP endpoints)
    ├── dto/              BookingRequest.java, BookingResponse.java          (API request/response shapes)
    ├── exception/         custom exceptions + GlobalExceptionHandler
    └── config/           DataInitializer.java  (seeds the 8 starting rooms)
```

## How to run

1. Open the project in IntelliJ / Eclipse / VS Code as a Maven project (`pom.xml` at the root).
2. By default it uses an **H2 in-memory database** — no setup needed, just run
   `HotelReservationApplication.main()`.
3. To use **MySQL** instead: in `application.properties`, comment out the H2
   block and uncomment the MySQL block, then set your own username/password.
4. The app starts on `http://localhost:8080`.

## Trying the API (example requests)

**List all rooms**
```
GET http://localhost:8080/api/rooms
```

**List only available rooms**
```
GET http://localhost:8080/api/rooms/available
```

**Book a room**
```
POST http://localhost:8080/api/reservations
Content-Type: application/json

{
  "guestName": "Sabiya",
  "roomNumber": 101,
  "checkIn": "2026-09-01",
  "checkOut": "2026-09-03",
  "nights": 2,
  "paymentMethod": "UPI",
  "paymentDetail": "sabiya@upi"
}
```

**Cancel a booking**
```
DELETE http://localhost:8080/api/reservations/BK-1001
```

**View a guest's bookings**
```
GET http://localhost:8080/api/reservations/guest/Sabiya
```

**View every booking**
```
GET http://localhost:8080/api/reservations
```

## Suggested next steps (great follow-ups once this is working)

- Add Spring Security + JWT so booking endpoints require login — a very common
  interview topic.
- Add pagination (`Pageable`) to `GET /api/reservations` once there's more data.
- Write a few `@SpringBootTest` / `@WebMvcTest` tests for `ReservationService`
  and `ReservationController` — testing is a big resume signal.
- Swap `ddl-auto=update` for Flyway migrations to show you understand schema
  versioning in real production systems.
- Containerize with a `Dockerfile` + `docker-compose.yml` (Spring Boot app + MySQL).
