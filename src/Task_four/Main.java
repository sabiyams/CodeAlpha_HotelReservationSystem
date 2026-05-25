package Task_four;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc    = new Scanner(System.in);
        Hotel   hotel = new Hotel();

        // ✅ Get user name
        System.out.print("Enter your name : ");
        String userName = sc.nextLine().trim();
        System.out.println("\n✅ Welcome, " + userName + "!");

        // ✅ Menu loop
        while (true) {
            System.out.println("\n====== HOTEL RESERVATION SYSTEM ======");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Book a Room");
            System.out.println("3. Cancel Reservation");
            System.out.println("4. View My Bookings");
            System.out.println("5. Exit");
            System.out.println("=======================================");
            System.out.print("Enter choice : ");

            String input = sc.nextLine().trim();

            if (!input.matches("[1-5]")) {
                System.out.println("❌ Invalid! Enter 1 to 5.");
                continue;
            }

            int choice = Integer.parseInt(input);

            switch (choice) {

                case 1:
                    hotel.displayRooms();
                    break;

                case 2:
                    hotel.displayRooms();
                    System.out.print("Enter Room Number            : ");
                    int roomNo  = Integer.parseInt(sc.nextLine().trim());

                    System.out.print("Enter Check-in  (DD-MM-YYYY) : ");
                    String checkIn  = sc.nextLine().trim();

                    System.out.print("Enter Check-out (DD-MM-YYYY) : ");
                    String checkOut = sc.nextLine().trim();

                    System.out.print("Enter No. of Nights          : ");
                    int nights = Integer.parseInt(sc.nextLine().trim());

                    hotel.bookRoom(userName, roomNo, checkIn, checkOut, nights);
                    break;

                case 3:
                    System.out.print("Enter Booking ID (ex: BK-1001) : ");
                    String bookingId = sc.nextLine().trim();
                    hotel.cancelReservation(bookingId);
                    break;

                case 4:
                    hotel.viewMyBookings(userName);
                    break;

                case 5:
                    System.out.println("\n✅ Thank you, " + userName + "! Goodbye! 👋");
                    sc.close();
                    return;
            }
        }
    }
}