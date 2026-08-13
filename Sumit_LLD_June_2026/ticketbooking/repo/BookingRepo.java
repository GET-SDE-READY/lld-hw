package designpatterns.Sumit_LLD_June_2026.ticketbooking.repo;

import designpatterns.Sumit_LLD_June_2026.ticketbooking.entities.Booking;

public class BookingRepo extends Database {

    public Booking findById(String bookingId) {
        return bookingList.stream()
                .filter(booking -> booking.getId().equals(bookingId))
                .findAny()
                .orElseThrow(() -> new RuntimeException("Booking not found by id: " + bookingId));
    }


    public void save(Booking booking) {
        bookingList.add(booking);
    }
}
