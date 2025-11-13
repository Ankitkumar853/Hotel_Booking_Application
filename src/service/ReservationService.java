package service;

import mode1.Customer;
import mode1.IRoomInterface;
import mode1.Reservation;

import java.util.*;

public class ReservationService {

    private static final ReservationService INSTANCE = new ReservationService();

    private final Map<String, IRoomInterface> rooms = new HashMap<>();
    private final Set<Reservation> reservations = new HashSet<>();

    private ReservationService() {}

    public static ReservationService getInstance() {
        return INSTANCE;
    }

    public void addRoom(IRoomInterface room) {
        if (room == null) return;
        rooms.put(room.getRoomNumber(), room);
    }

    public IRoomInterface getARoom(String roomId) {
        return rooms.get(roomId);
    }

    public Collection<IRoomInterface> getAllRooms() {
        return rooms.values();
    }

    private boolean overlaps(Date start1, Date end1, Date start2, Date end2) {
        if (start1 == null || end1 == null || start2 == null || end2 == null) return false;
        return start1.before(end2) && start2.before(end1);
    }

    public Reservation reserveARoom(Customer customer, IRoomInterface room, Date checkInDate, Date checkOutDate) {
        if (customer == null || room == null || checkInDate == null || checkOutDate == null) {
            throw new IllegalArgumentException("Invalid reservation input");
        }

        if (!rooms.containsKey(room.getRoomNumber())) {
            throw new IllegalArgumentException("Room not found: " + room.getRoomNumber());
        }

        for (Reservation r : reservations) {
            if (r.getRoom().getRoomNumber().equals(room.getRoomNumber())
                    && overlaps(checkInDate, checkOutDate, r.getCheckInDate(), r.getCheckOutDate())) {
                throw new IllegalStateException("Room already booked for the given date range.");
            }
        }

        Reservation reservation = new Reservation(customer, room, checkInDate, checkOutDate);
        reservations.add(reservation);
        return reservation;
    }

    public Collection<IRoomInterface> findRooms(Date checkInDate, Date checkOutDate) {
        if (checkInDate == null || checkOutDate == null) return Collections.emptyList();

        List<IRoomInterface> available = new ArrayList<>(rooms.values());
        for (Reservation r : reservations) {
            if (overlaps(checkInDate, checkOutDate, r.getCheckInDate(), r.getCheckOutDate())) {
                available.removeIf(room -> room.getRoomNumber().equals(r.getRoom().getRoomNumber()));
            }
        }
        return available;
    }

    public Collection<Reservation> getCustomersReservation(Customer customer) {
        if (customer == null) return Collections.emptyList();
        List<Reservation> list = new ArrayList<>();
        for (Reservation r : reservations) {
            if (customer.equals(r.getCustomer())) {
                list.add(r);
            }
        }
        return list;
    }

    public void printAllReservation() {
        if (reservations.isEmpty()) {
            System.out.println("No reservations found.");
            return;
        }
        for (Reservation r : reservations) {
            System.out.println(r);
            System.out.println("-----");
        }
    }
}
