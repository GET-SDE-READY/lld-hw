package designpatterns.Sumit_LLD_June_2026.ticketbooking.entities;

import designpatterns.Sumit_LLD_June_2026.ticketbooking.enums.SeatType;

import java.util.UUID;

public class Seat {
    private String id;
    private String row;
    private int seatNo;
    private SeatType seatType;

    public Seat(String row, int seatNo, SeatType seatType) {
        this.id = UUID.randomUUID().toString();
        this.row = row;
        this.seatNo = seatNo;
        this.seatType = seatType;
    }

    public String getRow() {
        return row;
    }

    public int getSeatNo() {
        return seatNo;
    }

    public SeatType getSeatType() {
        return seatType;
    }


    @Override
    public String toString() {
        return "Seat{" +
                "id='" + id + '\'' +
                ", row='" + row + '\'' +
                ", seatNo=" + seatNo +
                ", seatType=" + seatType +
                '}';
    }
}
