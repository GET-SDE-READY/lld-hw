package designpatterns.Sumit_LLD_June_2026.ticketbooking;

import designpatterns.Sumit_LLD_June_2026.ticketbooking.entities.*;
import designpatterns.Sumit_LLD_June_2026.ticketbooking.repo.Database;
import designpatterns.Sumit_LLD_June_2026.ticketbooking.services.BookingService;
import designpatterns.Sumit_LLD_June_2026.ticketbooking.services.ListingService;

import java.util.concurrent.CountDownLatch;

public class Driver {

    public static void main(String[] args) throws InterruptedException {
        ListingService listingService = new ListingService();
        BookingService bookingService = new BookingService();

        User user = Database.userList.stream().filter(user1 -> user1.getName().equals("sumit")).findFirst().orElseThrow(() -> new RuntimeException("user not found"));
        City city = Database.cityList.stream().filter(city1 -> city1.getName().equals("Mumbai")).findFirst().orElseThrow(() -> new RuntimeException("city not found"));

        Movie movie = listingService.searchMovie("BatMan").getFirst();
        System.out.println(movie);

        Show show = Database.showList.stream()
                .filter(show1 -> show1.getMovie().getId().equals(movie.getId())).findFirst().orElseThrow(() -> new RuntimeException("Show not found: " + movie.getName()));
        System.out.println(show);

        ShowSeat showSeatA2 = Database.showSeats.stream()
                .filter(showSeat1 -> showSeat1.getShow().getId().equals(show.getId())
                        && showSeat1.getSeat().getRow().equals("L") && showSeat1.getSeat().getSeatNo() == 5)
                .findFirst().orElseThrow(() -> new RuntimeException("ShowSeat not found: " + movie.getName()));
        System.out.println(showSeatA2);

        CountDownLatch latch = new CountDownLatch(1);

        Thread sumitThread = new Thread(() -> {
            try {
                latch.await();
                boolean success = bookingService.selectSeat(showSeatA2.getId());
                System.out.println(String.format("%s booking result: %s", user.getName(), success));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        Thread rohanThread = new Thread(() -> {
            try {
                latch.await();
                boolean success = bookingService.selectSeat(showSeatA2.getId());
                System.out.println(String.format("%s booking result: %s", "rohan", success));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        sumitThread.start();
        rohanThread.start();

        latch.countDown();

        sumitThread.join();
        rohanThread.join();
    }

}
