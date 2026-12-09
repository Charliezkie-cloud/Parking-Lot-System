package Models;

import Exceptions.InvalidPlateException;

public abstract class Vehicle {
    protected String plateNumber;

    public Vehicle(String plateNumber) throws InvalidPlateException {
        this.plateNumber = validatePlate(plateNumber);
    }

    //check plate: exactly 3 letters and 3 digits, in any order
    public static String validatePlate(String plateNumber) throws InvalidPlateException {
        if (plateNumber == null || plateNumber.trim().isEmpty()) {
            throw new InvalidPlateException("Plate number cannot be empty.");
        }
        String p = plateNumber.trim().toUpperCase();
        if (!p.matches("[A-Z0-9]+")) {
            throw new InvalidPlateException("Plate number may contain only 3 letters and 3 digits: " + p);
        }
        long letters = p.chars().filter(Character::isLetter).count();
        long digits = p.chars().filter(Character::isDigit).count();
        if (letters != 3 || digits != 3) {
            throw new InvalidPlateException("Plate number must have exactly 3 letters and 3 digits: " + p);
        }
        return p;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public static Vehicle create(String type, String plate) throws InvalidPlateException {
        switch (type) {
            case "Car":
                return new Car(plate);
            case "Motorcycle":
                return new Motorcycle(plate);
            case "Truck":
                return new Truck(plate);

                default: throw new IllegalArgumentException("Unknown vehicle type: " + type);
        }
    }

    public abstract double calculateFee(int hours);

    public abstract String getVehicleType();
}
