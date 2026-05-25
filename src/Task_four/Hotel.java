package Task_four;
import java.util.*;
import java.io.*;

public class Hotel {

    ArrayList<Room>        rooms        = new ArrayList<>();
    ArrayList<Reservation> reservations = new ArrayList<>();
    int bookingCounter = 1001; // auto booking ID

    //  Constructor — add rooms
    public Hotel() {
        // Standard Rooms
        rooms.add(new Room(101, "Standard", 2000));
        rooms.add(new Room(102, "Standard", 2000));
        rooms.add(new Room(103, "Standard", 2000));

        // Deluxe Rooms
        rooms.add(new Room(201, "Deluxe",   4500));
        rooms.add(new Room(202, "Deluxe",   4500));
        rooms.add(new Room(203, "Deluxe",   4500));

        // Suite Rooms
        rooms.add(new Room(301, "Suite",    9000));
        rooms.add(new Room(302, "Suite",    9000));

        // load saved bookings from file
        loadFromFile();
    }

    //  Display all rooms
    public void displayRooms() {
        System.out.println("\n=========== AVAILABLE ROOMS ===========");
        System.out.printf("%-6s %-12s %-15s %-15s%n",
                "No.", "Type", "Price/Night", "Status");
        System.out.println("----------------------------------------");
        for (Room room : rooms) {
            room.display();
        }
        System.out.println("========================================");
    }

    //  Find room by number
    public Room findRoom(int roomNumber) {
        for (Room room : rooms) {
            if (room.getRoomNumber() == roomNumber) {
                return room;
            }
        }
        return null; // not found
    }

    //  Book a room
    public Reservation bookRoom(String userName, int roomNumber,
                                 String checkIn, String checkOut,
                                 int nights) {
        Room room = findRoom(roomNumber);

        if (room == null) {
            System.out.println("❌ Room not found!");
            return null;
        }
        if (!room.isAvailable()) {
            System.out.println("❌ Room already booked!");
            return null;
        }

        // create booking ID
        String bookingId = "BK-" + bookingCounter++;

        // create reservation
        Reservation res = new Reservation(bookingId, userName,
                                           room, checkIn,
                                           checkOut, nights);

        // process payment
        boolean paid = Payment.processPayment(userName,
                                               res.totalAmount);
        if (!paid) {
            System.out.println("❌ Booking failed — payment not completed!");
            return null;
        }

        // confirm booking
        room.bookRoom();
        reservations.add(res);
        saveToFile(res);       // save to file
        res.display();
        return res;
    }

    // ✅ Cancel reservation
    public void cancelReservation(String bookingId) {
        for (Reservation res : reservations) {
            if (res.bookingId.equals(bookingId)) {
                res.room.cancelRoom(); // room available again
                reservations.remove(res);
                System.out.println("✅ Booking " + bookingId + " cancelled!");
                return;
            }
        }
        System.out.println("❌ Booking ID not found!");
    }

    // ✅ View user bookings
    public void viewMyBookings(String userName) {
        System.out.println("\n======= MY BOOKINGS =======");
        boolean found = false;
        for (Reservation res : reservations) {
            if (res.userName.equalsIgnoreCase(userName)) {
                res.display();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No bookings found for " + userName);
        }
    }

    // ✅ Save booking to file
    private void saveToFile(Reservation res) {
        try (FileWriter fw = new FileWriter("bookings.txt", true)) {
            fw.write(res.toFileString() + "\n");
        } catch (IOException e) {
            System.out.println("⚠️ Could not save booking to file.");
        }
    }

    // ✅ Load bookings from file on startup
    private void loadFromFile() {
        File file = new File("bookings.txt");
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(
                                  new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 8) {
                    int roomNo = Integer.parseInt(parts[2]);
                    Room room  = findRoom(roomNo);
                    if (room != null) {
                        room.bookRoom(); // mark as booked
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("⚠️ Could not load bookings.");
        }
    }
}