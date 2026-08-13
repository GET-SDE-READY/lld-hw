package designpatterns.Sumit_LLD_June_2026.ticketbooking.entities;

import designpatterns.Sumit_LLD_June_2026.ticketbooking.enums.SeatStatus;

import java.util.UUID;

public class ShowSeat {
    private String id;
    private Show show;
    private Seat seat;
    private SeatStatus seatStatus = SeatStatus.AVAILABLE;

    public ShowSeat(Show show, Seat seat) {
        this.id = UUID.randomUUID().toString();
        this.show = show;
        this.seat = seat;
    }

    public String getId() {
        return id;
    }

    public Show getShow() {
        return show;
    }

    public Seat getSeat() {
        return seat;
    }

    public SeatStatus getSeatStatus() {
        return seatStatus;
    }

    public void setSeatStatus(SeatStatus seatStatus) {
        this.seatStatus = seatStatus;
    }

    @Override
    public String toString() {
        return "ShowSeat{" +
                "id='" + id + '\'' +
                ", seat=" + seat +
                ", seatStatus=" + seatStatus +
                '}';
    }

}
