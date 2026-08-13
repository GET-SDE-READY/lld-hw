package designpatterns.Sumit_LLD_June_2026.ticketbooking.entities;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Theater {
    private String id;
    private String name;
    private List<Screen> screens = new ArrayList<>();;

    public Theater(String name) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.addScreens(this);
    }

    private void addScreens(Theater theater) {
        this.screens.addAll(
                List.of(
                        new Screen(1, this),
                        new Screen(2, this),
                        new Screen(3, this)
                )
        );
    }

    public String getName() {
        return name;
    }

    public List<Screen> getScreens() {
        return screens;
    }
}
