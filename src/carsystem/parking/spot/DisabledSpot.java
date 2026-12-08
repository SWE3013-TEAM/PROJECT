package carsystem.parking.spot;

import carsystem.common.vehicle.Vehicle;

public class DisabledSpot extends ParkingSpot {
    
    public DisabledSpot(String id) {
        super(id);
    }

    @Override
    public boolean canPark(Vehicle vehicle) {
        return vehicle.hasDisabledPermit();
    }
}
