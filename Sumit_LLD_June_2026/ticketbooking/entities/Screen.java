package designpatterns.Sumit_LLD_June_2026.ticketbooking.entities;

import designpatterns.Sumit_LLD_June_2026.ticketbooking.enums.SeatType;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Screen {
    private String id;
    private int screenNo;
    private Theater cinema;
    private List<Seat> seats = new ArrayList<>();

    public Screen(int screenNo, Theater cinema) {
        this.id = UUID.randomUUID().toString();
        this.screenNo = screenNo;
        this.cinema = cinema;
        createSeats();
    }

    private void createSeats() {
        for (int ascii = 65; ascii <= 80; ascii++)  {
            for (int i = 1; i <= 10; i++) {
                SeatType seatType;
                if (ascii <= 74) {
                    seatType = SeatType.Basic;
                } else if (ascii <= 77) {
                    seatType = SeatType.Standard;
                } else {
                    seatType = SeatType.Premium;
                }
                seats.add(new Seat(Character.toString(ascii), i, seatType));
            }
        }
    }

    public int getScreenNo() {
        return screenNo;
    }

    public void setScreenNo(int screenNo) {
        this.screenNo = screenNo;
    }

    public Theater getCinema() {
        return cinema;
    }

    public void setCinema(Theater cinema) {
        this.cinema = cinema;
    }

    public List<Seat> getSeats() {
        return seats;
    }

    public void setSeats(List<Seat> seats) {
        this.seats = seats;
    }

    public String getScreenName() {
        return this.cinema.getName().concat("-Screen "+this.screenNo);
    }

    @Override
    public String toString() {
        return "Screen{" +
                "id='" + id + '\'' +
                ", screenNo=" + screenNo +
                ", seats=" + seats.stream().map(seat -> seat.getRow() + "-" + seat.getSeatNo()).toList() +
                '}';
    }
}
