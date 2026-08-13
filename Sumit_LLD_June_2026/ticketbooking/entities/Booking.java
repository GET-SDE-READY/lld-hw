package designpatterns.Sumit_LLD_June_2026.ticketbooking.entities;


import designpatterns.Sumit_LLD_June_2026.ticketbooking.enums.BookingStatus;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class Booking {
    private String id;
    private User user;
    private List<ShowSeat> showSeats;
    private BookingStatus bookingStatus;
    private Integer totalPrice;
    private LocalDateTime createdAt;

    public Booking(User user, List<ShowSeat> showSeats, BookingStatus bookingStatus, Integer totalPrice) {
        this.id = UUID.randomUUID().toString();
        this.user = user;
        this.showSeats = showSeats;
        this.bookingStatus = bookingStatus;
        this.totalPrice = totalPrice;
        this.createdAt = LocalDateTime.now();
    }

    public User getUser() {
        return user;
    }

    public List<ShowSeat> getShowSeats() {
        return showSeats;
    }

    public BookingStatus getBookingStatus() {
        return bookingStatus;
    }

    public void setBookingStatus(BookingStatus bookingStatus) {
        this.bookingStatus = bookingStatus;
    }

    public Integer getTotalPrice() {
        return totalPrice;
    }

    public String getId() {
        return this.id;
    }

    @Override
    public String toString() {
        return "Booking{" +
                "user=" + user +
                ", showSeats=" + showSeats +
                ", bookingStatus=" + bookingStatus +
                ", totalPrice=" + totalPrice +
                '}';
    }
}
