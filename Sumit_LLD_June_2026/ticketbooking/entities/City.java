package designpatterns.Sumit_LLD_June_2026.ticketbooking.entities;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class City {
    private String id;
    private String name;
    private List<Theater> cinemaList;

    public City(String name) {
        this.name = name;
        this.id = UUID.randomUUID().toString();
        this.cinemaList = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public List<Theater> getCinemaList() {
        return cinemaList;
    }
}
