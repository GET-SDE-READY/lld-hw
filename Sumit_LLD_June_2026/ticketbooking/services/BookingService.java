package designpatterns.Sumit_LLD_June_2026.ticketbooking.services;

import designpatterns.Sumit_LLD_June_2026.ticketbooking.entities.Booking;
import designpatterns.Sumit_LLD_June_2026.ticketbooking.entities.ShowSeat;
import designpatterns.Sumit_LLD_June_2026.ticketbooking.entities.User;
import designpatterns.Sumit_LLD_June_2026.ticketbooking.enums.BookingStatus;
import designpatterns.Sumit_LLD_June_2026.ticketbooking.enums.SeatStatus;
import designpatterns.Sumit_LLD_June_2026.ticketbooking.repo.BookingRepo;
import designpatterns.Sumit_LLD_June_2026.ticketbooking.repo.ShowSeatRepo;
import designpatterns.Sumit_LLD_June_2026.ticketbooking.repo.UserRepo;

import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class BookingService {

    private ShowSeatRepo showSeatRepo;
    private UserRepo userRepo;
    private BookingRepo bookingRepo;
    private PaymentService paymentService;

    public BookingService() {
        this.showSeatRepo = new ShowSeatRepo();
        this.bookingRepo = new BookingRepo();
    }

    public boolean selectSeat(String showSeatId) {
        ShowSeat showSeat = showSeatRepo.findById(showSeatId);
        if (showSeat.getSeatStatus() != SeatStatus.AVAILABLE) {
            return false;
        }
        synchronized (showSeat) {
            if ( showSeatRepo.findById(showSeatId).getSeatStatus() != SeatStatus.AVAILABLE ) {
                return false;
            }
            showSeat.setSeatStatus(SeatStatus.BOOKING_IN_PROG);
            showSeatRepo.updateSeatStatus(showSeat);
        }
        return true;
    }

    private final ScheduledExecutorService schedular = Executors.newScheduledThreadPool(1);

    public void createBooking(List<ShowSeat> showSeats, String userId) {
        // create booking and set seats to WAITING_FOR_PAYMENT
        User user = userRepo.findById(userId);
        int totalPrice = showSeats.stream()
                .mapToInt(this::getSeatPrice)
                .sum();


        Booking booking = new Booking(user, showSeats, BookingStatus.IN_PRG, totalPrice);
        showSeats.forEach(showSeat -> showSeat.setSeatStatus(SeatStatus.WAITING_FOR_PAYMENT));
        bookingRepo.save(booking);

        String currentBookingId = booking.getId();

        // Start the clock
        schedular.schedule(() -> {
            checkPaymentStatus(currentBookingId);
        }, 10, TimeUnit.MINUTES);

    }

    private void checkPaymentStatus(String currentBookingId) {
        Booking booking = bookingRepo.findById(currentBookingId);
        if (booking == null) {
            System.out.println("Booking not found: " + currentBookingId);
            return;
        }
        synchronized (booking) {
            if (booking.getBookingStatus() == BookingStatus.SUCCESS) {
                return;
            }
            boolean isPaid = paymentService.isPaymentComplete(currentBookingId);

            if (isPaid) {
                booking.setBookingStatus(BookingStatus.SUCCESS);
                bookingRepo.save(booking);
                System.out.println("Booking confirmed: " + currentBookingId);
            } else {
                booking.setBookingStatus(BookingStatus.CANCELLED);
                bookingRepo.save(booking);
                booking.getShowSeats().forEach(showSeat -> showSeat.setSeatStatus(SeatStatus.AVAILABLE));

                System.out.println("Booking cancelled due to non-payment: " + currentBookingId);
            }
        }
    }

    private int getSeatPrice(ShowSeat showSeat) {
        int price = showSeat.getShow().getPrice();
        return (int) switch (showSeat.getSeat().getSeatType()) {
            case Premium -> price + (price * 0.5);
            case Standard -> price + (price * 0.25);
            default -> price + (price * 0.10);
        };
    }

    public void confirmBooking(String bookingId) {
        Booking booking = bookingRepo.findById(bookingId);
        synchronized (booking) {
            if (booking.getBookingStatus() == BookingStatus.CANCELLED) {
                System.out.println("Confirm Booking failed: " + bookingId);
            }
            booking.getShowSeats().forEach(showSeat -> showSeat.setSeatStatus(SeatStatus.BOOKED));
            booking.setBookingStatus(BookingStatus.SUCCESS);
        }
    }

    public void startShowAutoCancelTimer(ShowSeat showSeat) {

    }
}
