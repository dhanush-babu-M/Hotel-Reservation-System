package model;

public class Booking {
    private Customer customer;
    private Room room;
    private int numberOfRooms;
    private String date;
    private boolean foodIncluded;
    private String paymentMethod;
    private int totalAmount;

    public Booking(Customer customer, Room room, int numberOfRooms,
                   String date, boolean foodIncluded,
                   String paymentMethod, int totalAmount) {
        this.customer = customer;
        this.room = room;
        this.numberOfRooms = numberOfRooms;
        this.date = date;
        this.foodIncluded = foodIncluded;
        this.paymentMethod = paymentMethod;
        this.totalAmount = totalAmount;
    }

    public void printBill() {
        System.out.println("\n========= BILL RECEIPT =========");
        System.out.println("Customer Name : " + customer.getName());
        System.out.println("Date          : " + date);
        System.out.println("Persons       : " + customer.getPersons());
        System.out.println("Rooms Booked  : " + numberOfRooms);
        System.out.println("Room Type     : " + room.getType());
        System.out.println("Food Included : " + (foodIncluded ? "Yes" : "No"));
        System.out.println("Payment Mode  : " + paymentMethod);
        System.out.println("--------------------------------");
        System.out.println("TOTAL AMOUNT  : ₹" + totalAmount);
        System.out.println("================================");
    }
}