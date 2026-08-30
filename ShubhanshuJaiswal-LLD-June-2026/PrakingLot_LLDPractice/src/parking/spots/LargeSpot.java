package parking.spots;

import enums.SpotType;
import vehicles.Vehicle;

public class LargeSpot extends ParkingSpot {
    public LargeSpot(String spotId) { super(spotId, SpotType.LARGE); }

    @Override
    public boolean canFitVehicle(Vehicle vehicle) {
        return true; // Fits all vehicle types
    }
}
