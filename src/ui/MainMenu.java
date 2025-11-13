//package ui;
//
//public class MainMenu {
//
//}
package ui;

import mode1.*;
import service.CustomerService;
import service.ReservationService;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.Date;
import java.util.Scanner;

public class MainMenu {

    private static final CustomerService customerService = CustomerService.getInstance();
    private static final ReservationService reservationService = ReservationService.getInstance();
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd");
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;

        System.out.println("Welcome to the Hotel Reservation Application!");

        while (running) {
            printMenu();

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    findAndReserveRoom();
                    break;

                case "2":
                    seeMyReservations();
                    break;

                case "3":
                    createAccount();
                    break;

                case "4":
                    AdminMenu.showAdminMenu(); // We'll create AdminMenu next
                    break;

                case "5":
                    System.out.println("Thank you for using our Hotel Reservation System. Goodbye!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n========== MAIN MENU ==========");
        System.out.println("1. Find and reserve a room");
        System.out.println("2. See my reservations");
        System.out.println("3. Create an account");
        System.out.println("4. Admin");
        System.out.println("5. Exit");
        System.out.print("Enter your choice: ");
    }

    // Option 1: Find and reserve a room
    private static void findAndReserveRoom() {
        try {
            System.out.print("Enter check-in date (yyyy-MM-dd): ");
            Date checkIn = DATE_FORMAT.parse(scanner.nextLine().trim());

            System.out.print("Enter check-out date (yyyy-MM-dd): ");
            Date checkOut = DATE_FORMAT.parse(scanner.nextLine().trim());

            Collection<IRoomInterface> availableRooms = reservationService.findRooms(checkIn, checkOut);

            if (availableRooms.isEmpty()) {
                System.out.println("No rooms available for the given dates.");
                return;
            }

            System.out.println("Available rooms:");
            for (IRoomInterface room : availableRooms) {
                System.out.println(room);
            }

            System.out.print("Enter your email to reserve a room: ");
            String email = scanner.nextLine().trim();
            Customer customer = customerService.getCustomer(email);

            if (customer == null) {
                System.out.println("No account found. Please create an account first.");
                return;
            }

            System.out.print("Enter room number to reserve: ");
            String roomNumber = scanner.nextLine().trim();
            IRoomInterface room = reservationService.getARoom(roomNumber);

            if (room == null) {
                System.out.println("Invalid room number.");
                return;
            }

            reservationService.reserveARoom(customer, room, checkIn, checkOut);
            System.out.println("Reservation successful for " + customer);

        } catch (ParseException e) {
            System.out.println("Invalid date format. Please use yyyy-MM-dd.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Option 2: See my reservations
    private static void seeMyReservations() {
        System.out.print("Enter your email: ");
        String email = scanner.nextLine().trim();
        Customer customer = customerService.getCustomer(email);

        if (customer == null) {
            System.out.println("No account found with this email.");
            return;
        }

        Collection<Reservation> reservations = reservationService.getCustomersReservation(customer);

        if (reservations.isEmpty()) {
            System.out.println("You have no reservations.");
        } else {
            System.out.println("Your Reservations:");
            for (Reservation r : reservations) {
                System.out.println(r);
            }
        }
    }

    // Option 3: Create an account
    private static void createAccount() {
        System.out.print("Enter email (name@domain.com): ");
        String email = scanner.nextLine().trim();
        System.out.print("Enter first name: ");
        String firstName = scanner.nextLine().trim();
        System.out.print("Enter last name: ");
        String lastName = scanner.nextLine().trim();

        try {
            customerService.addCustomer(email, firstName, lastName);
            System.out.println("Account created successfully!");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
