package Task_four;
import java.util.*;

public class Payment {

    //  Simulate payment
    public static boolean processPayment(String userName,
                                          double amount) {
        Scanner sc = new Scanner(System.in);

        System.out.println("\n======= PAYMENT GATEWAY =======");
        System.out.printf ("Total Amount : Rs.%.2f%n", amount);
        System.out.println("Select Payment Method:");
        System.out.println("1. Credit Card");
        System.out.println("2. Debit Card");
        System.out.println("3. UPI");
        System.out.println("4. Cash");
        System.out.print  ("Enter choice : ");

        String choice = sc.nextLine().trim();

        switch (choice) {
            case "1":
                System.out.print("Enter Card Number (16 digits): ");
                String card = sc.nextLine().trim();
                if (card.length() == 16) {
                    printSuccess(userName, amount, "Credit Card");
                    return true;
                } else {
                    System.out.println("❌ Invalid Card Number!");
                    return false;
                }
            case "2":
                System.out.print("Enter Card Number (16 digits): ");
                String debit = sc.nextLine().trim();
                if (debit.length() == 16) {
                    printSuccess(userName, amount, "Debit Card");
                    return true;
                } else {
                    System.out.println("❌ Invalid Card Number!");
                    return false;
                }
            case "3":
                System.out.print("Enter UPI ID (ex: name@upi): ");
                String upi = sc.nextLine().trim();
                if (upi.contains("@")) {
                    printSuccess(userName, amount, "UPI");
                    return true;
                } else {
                    System.out.println("❌ Invalid UPI ID!");
                    return false;
                }
            case "4":
                printSuccess(userName, amount, "Cash");
                return true;

            default:
                System.out.println("❌ Invalid payment method!");
                return false;
        }
    }

    //  Print payment success
    private static void printSuccess(String userName,
                                      double amount,
                                      String method) {
        System.out.println("\n✅ PAYMENT SUCCESSFUL!");
        System.out.println("Name    : " + userName);
        System.out.printf ("Amount  : Rs.%.2f%n", amount);
        System.out.println("Method  : " + method);
        System.out.println("Status  : Confirmed ✅");
        System.out.println("================================");
    }
}