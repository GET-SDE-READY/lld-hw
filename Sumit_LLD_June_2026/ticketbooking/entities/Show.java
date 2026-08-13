package designpatterns.Sumit_LLD_June_2026.ticketbooking.entities;

import java.time.LocalDateTime;
import java.util.UUID;

public class Show {
    private String id;
    private Screen screen;
    private Movie movie;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Integer price;

    public Show(Screen screen, Movie movie, LocalDateTime startTime, Integer price) {
        this.id = UUID.randomUUID().toString();
        this.screen = screen;
        this.movie = movie;
        this.startTime = startTime;
        this.endTime = LocalDateTime.now();
        this.endTime.plusMinutes(movie.getTotalMinutes() + 30);

        this.price = price;
    }

    public Screen getScreen() {
        return screen;
    }

    public Movie getMovie() {
        return movie;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public Integer getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "Show{" +
                "id='" + id + '\'' +
                ", screen=" + screen +
                ", movie=" + movie +
                ", startTime=" + startTime +
                ", endTime=" + endTime +
                ", price=" + price +
                '}';
    }

    public String getId() {
        return this.id;
    }
}
