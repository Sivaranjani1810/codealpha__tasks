import java.io.*;
import java.util.*;

class Room {
    int roomNumber;
    String roomType;
    double price;
    boolean available;

    Room(int roomNumber, String roomType, double price) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.price = price;
        this.available = true;
    }
}

class Reservation {
    String customerName;
    int roomNumber;
    String roomType;
    double amount;

    Reservation(String customerName, int roomNumber, String roomType, double amount) {
        this.customerName = customerName;
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.amount = amount;
    }

    @Override
    public String toString() {
        return "Customer: " + customerName +
                ", Room No: " + roomNumber +
                ", Type: " + roomType +
                ", Amount Paid: ₹" + amount;
    }
}

public class HotelReservationSystem {

    static ArrayList<Room> rooms = new ArrayList<>();
    static ArrayList<Reservation> reservations = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        rooms.add(new Room(101, "Standard", 1500));
        rooms.add(new Room(102, "Standard", 1500));
        rooms.add(new Room(201, "Deluxe", 2500));
        rooms.add(new Room(202, "Deluxe", 2500));
        rooms.add(new Room(301, "Suite", 4000));

        while (true) {
            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Reservation");
            System.out.println("4. View Reservations");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    viewRooms();
                    break;
                case 2:
                    bookRoom();
                    break;
                case 3:
                    cancelReservation();
                    break;
                case 4:
                    viewReservations();
                    break;
                case 5:
                    System.out.println("Thank you for using Hotel Reservation System!");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    static void viewRooms() {
        System.out.println("\nAvailable Rooms:");
        for (Room room : rooms) {
            if (room.available) {
                System.out.println("Room No: " + room.roomNumber +
                        " | Type: " + room.roomType +
                        " | Price: ₹" + room.price);
            }
        }
    }

    static void bookRoom() {
        System.out.print("Enter Customer Name: ");
        sc.nextLine();
        String name = sc.nextLine();

        viewRooms();

        System.out.print("Enter Room Number to Book: ");
        int roomNo = sc.nextInt();

        for (Room room : rooms) {
            if (room.roomNumber == roomNo && room.available) {

                System.out.println("Room Price: ₹" + room.price);
                System.out.print("Proceed Payment? (yes/no): ");
                sc.nextLine();
                String payment = sc.nextLine();

                if (payment.equalsIgnoreCase("yes")) {

                    room.available = false;

                    Reservation reservation =
                            new Reservation(name,
                                    room.roomNumber,
                                    room.roomType,
                                    room.price);

                    reservations.add(reservation);

                    saveBooking(reservation);

                    System.out.println("Booking Successful!");
                } else {
                    System.out.println("Payment Cancelled.");
                }
                return;
            }
        }

        System.out.println("Room not available!");
    }

    static void cancelReservation() {
        System.out.print("Enter Room Number to Cancel: ");
        int roomNo = sc.nextInt();

        Iterator<Reservation> iterator = reservations.iterator();

        while (iterator.hasNext()) {
            Reservation reservation = iterator.next();

            if (reservation.roomNumber == roomNo) {

                iterator.remove();

                for (Room room : rooms) {
                    if (room.roomNumber == roomNo) {
                        room.available = true;
                    }
                }

                System.out.println("Reservation Cancelled Successfully!");
                return;
            }
        }

        System.out.println("Reservation Not Found!");
    }

    static void viewReservations() {

        if (reservations.isEmpty()) {
            System.out.println("No Reservations Found!");
            return;
        }

        System.out.println("\nBooking Details:");
        for (Reservation reservation : reservations) {
            System.out.println(reservation);
        }
    }

    static void saveBooking(Reservation reservation) {

        try {
            FileWriter fw = new FileWriter("bookings.txt", true);

            fw.write(reservation.toString() + "\n");
            fw.write("---------------------------------\n");

            fw.close();

        } catch (IOException e) {
            System.out.println("Error saving booking.");
        }
    }
}