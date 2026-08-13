package designpatterns.Sumit_LLD_June_2026.ticketbooking.repo;

import designpatterns.Sumit_LLD_June_2026.ticketbooking.entities.ShowSeat;

import java.util.Collections;
import java.util.List;

public class ShowSeatRepo extends Database {

    public ShowSeat findById(String showSeatId) {
        return showSeats.stream()
                .filter(showSeat -> showSeatId.equals(showSeat.getId()))
                .findAny()
                .orElseThrow(() -> new RuntimeException("ShowSeat not found by id - " + showSeatId));
    }

    public void updateSeatStatus(ShowSeat showSeat) {
        ShowSeat byId = findById(showSeat.getId());
        byId.setSeatStatus(showSeat.getSeatStatus());
    }


    public List<ShowSeat> showSeatAvailable(String showId) {
        //TODO
        return Collections.emptyList();
    }
}
