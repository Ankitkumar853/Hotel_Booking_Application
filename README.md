# Hotel Reservation System

This is a **console-based Java Hotel Reservation System** built in **IntelliJ IDEA**. It allows users to create accounts, search and reserve rooms, view their reservations, and provides an admin interface to manage rooms, customers, and reservations.

## Main Features

**Main Menu:**

1. Find and reserve a room
2. See my reservations
3. Create an account
4. Admin Menu
5. Exit

**Admin Menu:**

1. See all Customers
2. See all Rooms
3. See all Reservations
4. Add a Room
5. Back to Main Menu

## Class / File Descriptions

### Customer.java

Stores customer details: first name, last name, and email.

### IRoom.java

Interface for room structure.

### Room.java

Implementation of a paid room.

### FreeRoom.java

Represents rooms with zero price.

### Reservation.java

Stores reservation data: customer, room, check-in, and check-out dates.

### CustomerService.java

Handles creating customers, retrieving customers, and listing all customers.

### ReservationService.java

Manages rooms, reservations, finding available rooms, and listing reservations.

### HotelResource.java

User-facing API for Main Menu operations.

### AdminResource.java

Admin-facing API for Admin Menu operations.

### MainMenu.java

Handles user input and displays main menu operations.

### AdminMenu.java

Handles admin menu operations.

### HotelApplication.java

Main entry class that launches the application.

## Requirements

* JDK 11 or higher (recommended: JDK 17)
* IntelliJ IDEA (preferred for running the project)
* No external libraries required

## How to Run in IntelliJ IDEA

1. Open IntelliJ → **File > Open** → select your project folder.
2. Ensure the `src` folder is recognized and Java files load correctly.
3. Check JDK setup: **File > Project Structure > Project SDK** → choose JDK 11/17.
4. Open `HotelApplication.java`.
5. Right‑click → **Run 'HotelApplication.main()'**.
6. The console opens → follow on‑screen menu instructions.

## Usage Example

1. Choose **3** → Create Account.
2. Choose **1** → Enter check‑in and check‑out dates → select room.
3. Confirm reservation using your email.
4. Choose **2** → View your reservations.
5. Choose **4** → Access Admin Menu.

## Input Validation

* Email format is validated.
* Date formats must match your program’s expected format (e.g., yyyy-MM-dd).
* Duplicate accounts are not allowed.

## Sample Test Data

* Rooms: 101 (Single/100), 102 (Double/150), 103 (Free/0)
* Create 2-3 customers and test overlapping bookings.

## Troubleshooting

* If IntelliJ cannot run the project → check SDK.
* If main method not found → ensure `public static void main(String[] args)` exists.
* If date parsing fails → check the input format.

