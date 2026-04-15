package main;

import java.util.Scanner;
import service.HotelService;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HotelService service = new HotelService();

        System.out.println("====================================");
        System.out.println("   WELCOME TO HOTEL RESERVATION 🏨   ");
        System.out.println("====================================");

        while (true) {
            System.out.println("\n1. Book Room");
            System.out.println("2. Check Availability");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    service.bookRoom(sc);
                    break;
                case 2:
                    service.checkAvailability();
                    break;
                case 3:
                    System.out.println("🙏 Thank you! Visit Again.");
                    return;
                default:
                    System.out.println("❌ Invalid choice!");
            }
        }
    }
}