//package mode1;
//
//import java.util.Date;
//
//public class Reservation {
//    Customer customer;
//    IRoomInterface room;
//    Date checkInDate;
//    Date checkOutDate;
//
//    @Override
//    public String toString() {
//        return "Reservation Details:\n" +
//                "Customer: " + customer + "\n" +
//                "Room: " + room + "\n" +
//                "Check-in Date: " + checkInDate + "\n" +
//                "Check-out Date: " + checkOutDate;
//    };
//}

package mode1;

import java.util.Date;
import java.util.Objects;

public class Reservation {

    private final Customer customer;
    private final IRoomInterface room;
    private final Date checkInDate;
    private final Date checkOutDate;

    public Reservation(Customer customer, IRoomInterface room, Date checkInDate, Date checkOutDate) {
        if (customer == null) throw new IllegalArgumentException("customer cannot be null");
        if (room == null) throw new IllegalArgumentException("room cannot be null");
        if (checkInDate == null || checkOutDate == null)
            throw new IllegalArgumentException("dates cannot be null");
        if (checkOutDate.before(checkInDate))
            throw new IllegalArgumentException("checkOutDate must be after checkInDate");

        this.customer = customer;
        this.room = room;
        this.checkInDate = new Date(checkInDate.getTime());
        this.checkOutDate = new Date(checkOutDate.getTime());
    }

    // ✅ REQUIRED GETTERS (these fix your “Cannot resolve method” error)
    public Date getCheckInDate() {
        return new Date(checkInDate.getTime());
    }

    public Date getCheckOutDate() {
        return new Date(checkOutDate.getTime());
    }

    public Customer getCustomer() {
        return customer;
    }

    public IRoomInterface getRoom() {
        return room;
    }

    @Override
    public String toString() {
        return "Reservation Details:\n" +
                "Customer: " + customer + "\n" +
                "Room: " + room + "\n" +
                "Check-in Date: " + checkInDate + "\n" +
                "Check-out Date: " + checkOutDate;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Reservation)) return false;
        Reservation that = (Reservation) o;
        return Objects.equals(customer, that.customer) &&
                Objects.equals(room.getRoomNumber(), that.room.getRoomNumber()) &&
                Objects.equals(checkInDate, that.checkInDate) &&
                Objects.equals(checkOutDate, that.checkOutDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(customer, room.getRoomNumber(), checkInDate, checkOutDate);
    }
}
