package Task_four;

public class Room {

    //  Room properties
    int roomNumber;
    String roomType;   // Standard, Deluxe, Suite
    double price;      // price per night
    boolean isAvailable;

    // Constructor
    public Room(int roomNumber, String roomType, double price) {
        this.roomNumber  = roomNumber;
        this.roomType    = roomType;
        this.price       = price;
        this.isAvailable = true; // default available
    }

    // Getters
    public int getRoomNumber()   { return roomNumber; }
    public String getRoomType()  { return roomType; }
    public double getPrice()     { return price; }
    public boolean isAvailable() { return isAvailable; }

    //  Book the room — availability false చేయి
    public void bookRoom() {
        this.isAvailable = false;
    }

    //  Cancel booking — availability true చేయి
    public void cancelRoom() {
        this.isAvailable = true;
    }

    //  Display room info
    public void display() {
        String status = isAvailable ? "Available ✅" : "Booked ❌";
        System.out.printf("%-6d %-12s %-15s %-15s%n",
                roomNumber, roomType,
                "Rs." + price + "/night", status);
    }
}