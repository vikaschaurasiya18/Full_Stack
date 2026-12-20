package Programs;

import java.util.*;

public class AirlineAiReservation {
    // A one-dimensional array to represent the seating chart (10 seats)
    private static boolean[] seats = new boolean[10];

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        while (true) {
            System.out.println("Please type 1 for First Class and 2 for Economy:");
            int choice = input.nextInt();

            if (choice == 1) {
                if (!assignFirstClass()) {
                    // If first class is full, offer economy seating
                    System.out.println("First class is full. Would you like to be placed in Economy? (yes/no)");
                    String response = input.next();
                    if (response.equalsIgnoreCase("yes")) {
                        if (!assignEconomy()) {
                            System.out.println("Economy is also full. Next flight leaves in 3 hours.");
                        }
                    } else {
                        System.out.println("Next flight leaves in 3 hours.");
                    }
                }
            } else if (choice == 2) {
                if (!assignEconomy()) {
                    // If economy is full, offer first-class seating
                    System.out.println("Economy is full. Would you like to be placed in First Class? (yes/no)");
                    String response = input.next();
                    if (response.equalsIgnoreCase("yes")) {
                        if (!assignFirstClass()) {
                            System.out.println("First class is also full. Next flight leaves in 3 hours.");
                        }
                    } else {
                        System.out.println("Next flight leaves in 3 hours.");
                    }
                }
            } else {
                System.out.println("Invalid choice. Please choose 1 or 2.");
            }

            // Check if all seats are booked
            if (isPlaneFull()) {
                System.out.println("All seats are booked. Next flight leaves in 3 hours.");
                break;
            }
        }
        input.close();
    }
    // Assign a seat in the first-class section (seats 1-5)
    private static boolean assignFirstClass() {
        for (int i = 0; i < 5; i++) {
            if (!seats[i]) {
                seats[i] = true;
                System.out.println("Boarding pass: Seat " + (i + 1) + " (First Class)");
                return true;
            }
        }
        return false; // First class is full
    }
    // Assign a seat in the economy section (seats 6-10)
    private static boolean assignEconomy() {
        for (int i = 5; i < 10; i++) {
            if (!seats[i]) {
                seats[i] = true;
                System.out.println("Boarding pass: Seat " + (i + 1) + " (Economy)");
                return true;
            }
        }
        return false; // Economy is full
    }
    // Check if the entire plane is full
    private static boolean isPlaneFull() {
        for (boolean seat : seats) {
            if (!seat) {
                return false;
            }
        }
        return true;
    }
}