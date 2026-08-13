package designpatterns.Sumit_LLD_June_2026.ticketbooking.entities;

import java.util.UUID;

public class Movie {
    private String id;
    private String name;
    private Integer totalMinutes;
//    private String director;

    public Movie(String name, Integer totalMinutes) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.totalMinutes = totalMinutes;
    }

    public String getName() {
        return name;
    }

    public Integer getTotalMinutes() {
        return totalMinutes;
    }

    @Override
    public String toString() {
        return "Movie{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", totalMinutes=" + totalMinutes +
                '}';
    }

    public String getId() {
        return this.id;
    }
}
