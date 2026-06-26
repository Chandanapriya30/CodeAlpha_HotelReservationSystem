import java.util.*;
import java.io.*;

class Room {
    int roomNumber;
    String category;
    double price;
    boolean booked;

    Room(int roomNumber, String category, double price) {
        this.roomNumber = roomNumber;
        this.category = category;
        this.price = price;
        this.booked = false;
    }

    void displayRoom() {
        System.out.println("----------------------------------");
        System.out.println("Room No : " + roomNumber);
        System.out.println("Category: " + category);
        System.out.println("Price   : ₹" + price);
        System.out.println("Status  : " + (booked ? "Booked" : "Available"));
    }
}

class Reservation {
    String customerName;
    Room room;

    Reservation(String customerName, Room room) {
        this.customerName = customerName;
        this.room = room;
    }

    void displayReservation() {
        System.out.println("----------------------------------");
        System.out.println("Customer : " + customerName);
        System.out.println("Room No  : " + room.roomNumber);
        System.out.println("Category : " + room.category);
        System.out.println("Amount   : ₹" + room.price);
    }
}

public class Main {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<Room> rooms = new ArrayList<>();
    static ArrayList<Reservation> reservations = new ArrayList<>();

    static {

        rooms.add(new Room(101,"Standard",1500));
        rooms.add(new Room(102,"Standard",1500));

        rooms.add(new Room(201,"Deluxe",2500));
        rooms.add(new Room(202,"Deluxe",2500));

        rooms.add(new Room(301,"Suite",5000));
        rooms.add(new Room(302,"Suite",5000));
    }

    static void showRooms(){

        System.out.println("\n===== AVAILABLE ROOMS =====");

        for(Room r: rooms){
            r.displayRoom();
        }
    }

    static Room searchRoom(int roomNo){

        for(Room r: rooms){

            if(r.roomNumber==roomNo){
                return r;
            }
        }

        return null;
    }
        // Book a Room
    static void bookRoom() {

        showRooms();

        System.out.print("\nEnter Room Number: ");
        int roomNo = sc.nextInt();
        sc.nextLine();

        Room room = searchRoom(roomNo);

        if (room == null) {
            System.out.println("Room not found!");
            return;
        }

        if (room.booked) {
            System.out.println("Room is already booked!");
            return;
        }

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        room.booked = true;

        Reservation reservation = new Reservation(name, room);
        reservations.add(reservation);

        System.out.println("\nBooking Successful!");

        saveBookings();
    }

    // Cancel Reservation
    static void cancelReservation() {

        System.out.print("Enter Room Number to Cancel: ");
        int roomNo = sc.nextInt();

        for (Reservation reservation : reservations) {

            if (reservation.room.roomNumber == roomNo) {

                reservation.room.booked = false;
                reservations.remove(reservation);

                System.out.println("Reservation Cancelled Successfully!");

                saveBookings();

                return;
            }
        }

        System.out.println("Reservation Not Found!");
    }

    // View Reservations
    static void viewReservations() {

        System.out.println("\n===== BOOKING DETAILS =====");

        if (reservations.isEmpty()) {

            System.out.println("No Reservations Found.");
            return;
        }

        for (Reservation reservation : reservations) {

            reservation.displayReservation();
        }
    }

    // Payment
    static void payment() {

        System.out.print("Enter Room Number: ");
        int roomNo = sc.nextInt();

        for (Reservation reservation : reservations) {

            if (reservation.room.roomNumber == roomNo) {

                System.out.println("\n===== PAYMENT =====");
                System.out.println("Customer : " + reservation.customerName);
                System.out.println("Amount   : ₹" + reservation.room.price);

                System.out.println("\nPayment Successful!");

                return;
            }
        }

        System.out.println("Reservation Not Found!");
    }

    // Save Bookings to File
    static void saveBookings() {

        try {

            PrintWriter writer = new PrintWriter(new FileWriter("bookings.txt"));

            for (Reservation reservation : reservations) {

                writer.println(
                        reservation.customerName + "," +
                        reservation.room.roomNumber + "," +
                        reservation.room.category + "," +
                        reservation.room.price);
            }

            writer.close();

        } catch (Exception e) {

            System.out.println("Error Saving File.");
        }
    }

        // Main Method
    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n========================================");
            System.out.println("      HOTEL RESERVATION SYSTEM");
            System.out.println("========================================");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Search Room");
            System.out.println("3. Book Room");
            System.out.println("4. Cancel Reservation");
            System.out.println("5. View Reservations");
            System.out.println("6. Payment");
            System.out.println("7. Exit");

            System.out.print("\nEnter your choice: ");

            choice = sc.nextInt();

            switch(choice){

                case 1:
                    showRooms();
                    break;

                case 2:

                    System.out.print("Enter Room Number: ");

                    int roomNo = sc.nextInt();

                    Room room = searchRoom(roomNo);

                    if(room == null){

                        System.out.println("Room Not Found!");

                    }else{

                        room.displayRoom();
                    }

                    break;

                case 3:
                    bookRoom();
                    break;

                case 4:
                    cancelReservation();
                    break;

                case 5:
                    viewReservations();
                    break;

                case 6:
                    payment();
                    break;

                case 7:
                    System.out.println("\nThank You for using Hotel Reservation System.");
                    break;

                default:
                    System.out.println("Invalid Choice!");

            }

        } while(choice != 7);

        sc.close();

    }
}