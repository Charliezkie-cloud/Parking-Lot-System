package Models;

import Exceptions.InvalidPlateException;

public class Car extends Vehicle {
    private static final double RATE_PER_HOUR = 35.0;

    public Car(String plate) throws InvalidPlateException {
        super(plate);
    }

    @Override
    public double calculateFee(int hours) {
        return hours * RATE_PER_HOUR;
    }

    @Override
    public String getVehicleType() {
        return "Car";
    }
}
