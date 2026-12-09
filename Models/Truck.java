package Models;

import Exceptions.InvalidPlateException;

public class Truck extends Vehicle {
    private static final double RATE_PER_HOUR = 45.0;

    public Truck(String plate) throws InvalidPlateException {
        super(plate);
    }

    @Override
    public double calculateFee(int hours) {
        return hours * RATE_PER_HOUR;
    }

    @Override
    public String getVehicleType() {
        return "Truck";
    }
}
