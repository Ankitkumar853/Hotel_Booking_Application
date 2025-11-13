//package ui;
//
//public class AdminMenu {
//}
package ui;

import mode1.Customer;
import mode1.IRoomInterface;
import mode1.FreeRoom;
import mode1.Room;
import mode1.RoomType;
import service.CustomerService;
import service.ReservationService;

import java.util.Collection;
import java.util.Scanner;

public class AdminMenu {

    private static final CustomerService customerService = CustomerService.getInstance();
    private static final ReservationService reservationService = ReservationService.getInstance();
    private static final Scanner scanner = new Scanner(System.in);


    public static void showAdminMenu() {
        boolean backToMain = false;

        while (!backToMain) {
            printAdminMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    seeAllCustomers();
                    break;

                case "2":
                    seeAllRooms();
                    break;

                case "3":
                    seeAllReservations();
                    break;

                case "4":
                    addARoom();
                    break;

                case "5":
                    backToMain = true; // return to MainMenu
                    break;

                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private static void printAdminMenu() {
        System.out.println("\n===== ADMIN MENU =====");
        System.out.println("1. See all Customers");
        System.out.println("2. See all Rooms");
        System.out.println("3. See all Reservations");
        System.out.println("4. Add a Room");
        System.out.println("5. Back to Main Menu");
        System.out.print("Enter your choice: ");
    }

    private static void seeAllCustomers() {
        Collection<Customer> customers = customerService.getAllCustomers();
        if (customers.isEmpty()) {
            System.out.println("No customers found.");
            return;
        }
        System.out.println("All Customers:");
        for (Customer c : customers) {
            System.out.println(c);
        }
    }

    private static void seeAllRooms() {
        Collection<IRoomInterface> rooms = reservationService.getAllRooms(); // see note below
        if (rooms == null || rooms.isEmpty()) {
            System.out.println("No rooms found.");
            return;
        }
        System.out.println("All Rooms:");
        for (IRoomInterface r : rooms) {
            System.out.println(r);
        }
    }

    private static void seeAllReservations() {
        reservationService.printAllReservation();
    }

    private static void addARoom() {
        try {
            System.out.print("Enter room number: ");
            String roomNumber = scanner.nextLine().trim();

            System.out.print("Enter price (0 for free): ");
            String priceStr = scanner.nextLine().trim();
            Double price = Double.parseDouble(priceStr);

            System.out.print("Enter room type (SINGLE/DOUBLE): ");
            String typeStr = scanner.nextLine().trim().toUpperCase();
            RoomType roomType = RoomType.valueOf(typeStr);

            if (price == 0.0) {
                reservationService.addRoom(new FreeRoom(roomNumber, roomType));
            } else {
                reservationService.addRoom(new Room(roomNumber, price, roomType));
            }

            System.out.println("Room added successfully: " + reservationService.getARoom(roomNumber));
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid input: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error adding room: " + e.getMessage());
        }
    }
}
