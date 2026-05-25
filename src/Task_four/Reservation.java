package Task_four;

public class Reservation {

    // Booking properties
    String bookingId;
    String userName;
    Room   room;
    String checkIn;
    String checkOut;
    int    nights;
    double totalAmount;

    //  Constructor
    public Reservation(String bookingId, String userName,
                       Room room, String checkIn,
                       String checkOut, int nights) {
        this.bookingId   = bookingId;
        this.userName    = userName;
        this.room        = room;
        this.checkIn     = checkIn;
        this.checkOut    = checkOut;
        this.nights      = nights;
        this.totalAmount = room.getPrice() * nights; // auto calculate
    }

    // Display booking details
    public void display() {
        System.out.println("\n======= BOOKING DETAILS =======");
        System.out.println("Booking ID   : " + bookingId);
        System.out.println("Name         : " + userName);
        System.out.println("Room No      : " + room.getRoomNumber());
        System.out.println("Room Type    : " + room.getRoomType());
        System.out.println("Check-in     : " + checkIn);
        System.out.println("Check-out    : " + checkOut);
        System.out.println("Nights       : " + nights);
        System.out.printf ("Total Amount : Rs.%.2f%n", totalAmount);
        System.out.println("================================");
    }

    // Save to file format
    public String toFileString() {
        return bookingId + "," + userName + "," +
               room.getRoomNumber() + "," + room.getRoomType() + "," +
               checkIn + "," + checkOut + "," +
               nights + "," + totalAmount;
    }
}