package parking.spots;

import enums.SpotType;
import enums.VehicleType;
import vehicles.Vehicle;

public class MotorcycleSpot extends ParkingSpot {
    public MotorcycleSpot(String spotId) { super(spotId, SpotType.MOTORCYCLE); }

    @Override
    public boolean canFitVehicle(Vehicle vehicle) {
        return vehicle.getVehicleType() == VehicleType.MOTORCYCLE;
    }
}
