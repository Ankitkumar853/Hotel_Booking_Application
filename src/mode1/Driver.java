//package mode1;
//
//public class Driver {
//    public static void main(String[] args) {
//        try {
//            Customer customer = new Customer("first", "second", "email");
//            System.out.println(customer);
//        } catch (IllegalArgumentException e) {
//            System.out.println("Exception caught: " + e.getMessage());
//        }
//    }
//}
package mode1;

import service.CustomerService;
import service.ReservationService;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.Date;
import java.util.Scanner;

public class Driver {

    private static final SimpleDateFormat DATE_FMT = new SimpleDateFormat("yyyy-MM-dd");

    public static void main(String[] args) {
        CustomerService cs = CustomerService.getInstance();
        ReservationService rs = ReservationService.getInstance();

        // Seed some rooms (admin / test data)
        rs.addRoom(new Room("101", 2000.0, RoomType.SINGLE));
        rs.addRoom(new Room("102", 2500.0, RoomType.DOUBLE));
        rs.addRoom(new FreeRoom("103", RoomType.SINGLE));

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n--- Hotel Reservation Menu ---");
            System.out.println("1. Add customer");
            System.out.println("2. Add room");
            System.out.println("3. Find available rooms");
            System.out.println("4. Reserve a room");
            System.out.println("5. Print all reservations");
            System.out.println("6. List customers");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    System.out.print("Email: ");
                    String email = scanner.nextLine().trim();
                    System.out.print("First name: ");
                    String first = scanner.nextLine().trim();
                    System.out.print("Last name: ");
                    String last = scanner.nextLine().trim();
                    try {
                        cs.addCustomer(email, first, last);
                        System.out.println("Customer added: " + cs.getCustomer(email));
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case "2":
                    System.out.print("Room number: ");
                    String rn = scanner.nextLine().trim();
                    System.out.print("Price (e.g., 1500 or 0): ");
                    String priceStr = scanner.nextLine().trim();
                    System.out.print("Type (SINGLE/DOUBLE): ");
                    String typeStr = scanner.nextLine().trim().toUpperCase();
                    try {
                        Double price = Double.parseDouble(priceStr);
                        RoomType rt = RoomType.valueOf(typeStr);
                        if (price == 0.0) {
                            rs.addRoom(new FreeRoom(rn, rt));
                        } else {
                            rs.addRoom(new Room(rn, price, rt));
                        }
                        System.out.println("Room added: " + rs.getARoom(rn));
                    } catch (Exception e) {
                        System.out.println("Error adding room: " + e.getMessage());
                    }
                    break;

                case "3":
                    try {
                        Date in = readDate(scanner, "Check-in date (yyyy-MM-dd): ");
                        Date out = readDate(scanner, "Check-out date (yyyy-MM-dd): ");
                        Collection<IRoomInterface> avail = rs.findRooms(in, out);
                        System.out.println("Available rooms:");
                        for (IRoomInterface r : avail) {
                            System.out.println(r);
                        }
                    } catch (ParseException e) {
                        System.out.println("Invalid date format.");
                    }
                    break;

                case "4":
                    try {
                        System.out.print("Customer email: ");
                        String custEmail = scanner.nextLine().trim();
                        Customer customer = cs.getCustomer(custEmail);
                        if (customer == null) {
                            System.out.println("Customer not found. Please add the customer first.");
                            break;
                        }
                        System.out.print("Room number: ");
                        String roomNo = scanner.nextLine().trim();
                        IRoomInterface room = rs.getARoom(roomNo);
                        if (room == null) {
                            System.out.println("Room not found.");
                            break;
                        }
                        Date inDate = readDate(scanner, "Check-in date (yyyy-MM-dd): ");
                        Date outDate = readDate(scanner, "Check-out date (yyyy-MM-dd): ");
                        try {
                            rs.reserveARoom(customer, room, inDate, outDate);
                            System.out.println("Reservation successful for " + customer);
                        } catch (IllegalStateException | IllegalArgumentException ex) {
                            System.out.println("Could not reserve: " + ex.getMessage());
                        }
                    } catch (ParseException e) {
                        System.out.println("Invalid date format.");
                    }
                    break;

                case "5":
                    rs.printAllReservation();
                    break;

                case "6":
                    System.out.println("Customers:");
                    for (Customer c : cs.getAllCustomers()) {
                        System.out.println(c);
                    }
                    break;

                case "0":
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }

        scanner.close();
        System.out.println("Exiting. Goodbye!");
    }

    private static Date readDate(Scanner scanner, String prompt) throws ParseException {
        System.out.print(prompt);
        String s = scanner.nextLine().trim();
        return DATE_FMT.parse(s);
    }
}
