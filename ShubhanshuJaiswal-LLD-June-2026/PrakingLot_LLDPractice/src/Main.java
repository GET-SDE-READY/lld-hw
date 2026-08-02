import entity.Level;
import entity.ParkingLot;
import entity.ParkingTicket;
import parking.spots.CompactSpot;
import parking.spots.LargeSpot;
import parking.spots.MotorcycleSpot;
import parking.spots.ParkingSpot;
import vehicles.Car;
import vehicles.Motorcycle;
import vehicles.Truck;
import vehicles.Vehicle;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Create spots
        List<ParkingSpot> spots = Arrays.asList(
                new MotorcycleSpot("M-101"),
                new CompactSpot("C-101"),
                new LargeSpot("L-101")
        );

        // Create level
        Level level1 = new Level(1, spots);

        // Initialize ParkingLot
        ParkingLot lot = ParkingLot.getInstance("City Garage", Collections.singletonList(level1));

        // Park vehicles
        Vehicle bike = new Motorcycle("BIKE-111");
        Vehicle car = new Car("CAR-222");
        Vehicle truck = new Truck("TRUCK-333");

        ParkingTicket bikeTicket = lot.parkVehicle(bike);
        ParkingTicket carTicket = lot.parkVehicle(car);
        ParkingTicket truckTicket = lot.parkVehicle(truck);

        // Try to park when full
        Vehicle extraCar = new Car("CAR-444");
        lot.parkVehicle(extraCar);

        // Unpark vehicle
        if (carTicket != null) {
            lot.unparkVehicle(carTicket.getTicketId());
        }
    }
}