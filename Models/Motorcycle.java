package Models;

import Exceptions.InvalidPlateException;

public class Motorcycle extends Vehicle {
    private static final double RATE_PER_HOUR = 15.0;

    public Motorcycle(String plate) throws InvalidPlateException {
        super(plate);
    }

    @Override
    public double calculateFee(int hours) {
        return hours * RATE_PER_HOUR;
    }

    @Override
    public String getVehicleType() {
        return "Motorcycle";
    }
}
