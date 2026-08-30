package strategy;

import entity.ParkingTicket;

public interface FeeCalculationStrategy {
    double calculateFee(ParkingTicket ticket);
}