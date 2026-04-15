package service;

import java.util.Scanner;
import model.*;
import util.Constants;

public class HotelService {

    private int totalRooms = 10;
    private int availableRooms = totalRooms;

    public void checkAvailability() {
        System.out.println("🛏️ Available Rooms: " + availableRooms);
    }

    public void bookRoom(Scanner sc) {

        if (availableRooms == 0) {
            System.out.println("❌ No rooms available!");
            return;
        }

        sc.nextLine(); // clear buffer

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        System.out.print("Number of Persons: ");
        int persons = sc.nextInt();

        sc.nextLine();
        System.out.print("Enter Booking Date (dd-mm-yyyy): ");
        String date = sc.nextLine();

        System.out.print("Number of Rooms: ");
        int rooms = sc.nextInt();

        if (rooms > availableRooms) {
            System.out.println("❌ Only " + availableRooms + " rooms available!");
            return;
        }

        // Room Type
        System.out.println("\nSelect Room Type:");
        System.out.println("1. AC Room (₹2000)");
        System.out.println("2. Non-AC Room (₹1000)");
        int typeChoice = sc.nextInt();

        Room room;
        if (typeChoice == 1) {
            room = new Room("AC", Constants.AC_PRICE);
        } else {
            room = new Room("Non-AC", Constants.NON_AC_PRICE);
        }

        // Food Option
        System.out.println("\nFood Option:");
        System.out.println("1. With Food (₹500/person)");
        System.out.println("2. Without Food");
        int foodChoice = sc.nextInt();

        boolean foodIncluded = (foodChoice == 1);

        // Payment
        System.out.println("\nPayment Method:");
        System.out.println("1. Cash");
        System.out.println("2. UPI");
        System.out.println("3. Card");
        int payChoice = sc.nextInt();

        String paymentMethod = switch (payChoice) {
            case 1 -> "Cash";
            case 2 -> "UPI";
            case 3 -> "Card";
            default -> "Unknown";
        };

        // Cost Calculation
        int roomCost = rooms * room.getPrice();
        int foodCost = foodIncluded ? persons * Constants.FOOD_PRICE : 0;
        int totalAmount = roomCost + foodCost;

        // Reduce rooms
        availableRooms -= rooms;

        // Create objects
        Customer customer = new Customer(name, persons);

        Booking booking = new Booking(
                customer,
                room,
                rooms,
                date,
                foodIncluded,
                paymentMethod,
                totalAmount
        );

        // Print bill
        booking.printBill();

        System.out.println("\n✅ Room booked successfully!");
    }
}