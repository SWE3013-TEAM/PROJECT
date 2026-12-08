package carsystem.parking.spot;

import carsystem.common.vehicle.Vehicle;

public class RegularSpot extends ParkingSpot {
    
    public RegularSpot(String id) {
        super(id);
    }

    @Override
    public boolean canPark(Vehicle vehicle) {
        return true;
    }
}
