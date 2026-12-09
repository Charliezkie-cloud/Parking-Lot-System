package Models;

import Exceptions.*;

import java.time.*;

public class ParkingTicket {
    private static int nextTicketNumber = 1; //counter for ticket IDs

    private final String ticketId;
    private final Vehicle vehicle;
    private final LocalDateTime entryTime;
    private LocalDateTime exitTime; //null while the vehicle is still parked
    private double amountPaid;

    //new ticket and next number when a vehicle enters
    public ParkingTicket(Vehicle vehicle, LocalDateTime entryTime) {
        this.vehicle = vehicle;
        this.entryTime = entryTime;
        this.ticketId = String.format("%05d", nextTicketNumber++); //00001, 00002, ...
    }

    //used restoring ticket from data file
    private ParkingTicket(String ticketId, Vehicle vehicle, LocalDateTime entryTime) {
        this.ticketId = ticketId;
        this.vehicle = vehicle;
        this.entryTime = entryTime;
        if (ticketId.matches("\\d+")) {
            //keep the counter ahead of every saved number and not repeat ID
            nextTicketNumber = Math.max(nextTicketNumber, Integer.parseInt(ticketId) + 1);
        }
    }

    //closes the ticket, validate exit time then compute fee
    public void close(LocalDateTime exit) throws InvalidTimeException {
        if (!isActive()) {
            throw new InvalidTimeException("Ticket " + ticketId + " is already closed.");
        }
        if (exit.isBefore(entryTime)) {
            throw new InvalidTimeException("Exit time cannot be earlier than the entry time.");
        }
        this.exitTime = exit;
        this.amountPaid = vehicle.calculateFee(getHoursParked());
    }

    //hours parked rounded up, minimum of one hour
    public int getHoursParked() {
        LocalDateTime end = (exitTime != null) ? exitTime : LocalDateTime.now();
        long minutes = Duration.between(entryTime, end).toMinutes();
        int hours = (int) Math.ceil(minutes / 60.0);
        return Math.max(1, hours);
    }

    public boolean isActive() {
        return exitTime == null;
    }

    public String getTicketId() {
        return ticketId;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public LocalDateTime getExitTime() {
        return exitTime;
    }

    public double getAmountPaid() {
        return amountPaid;
    }

    //one line/ticket - id|plate|type|entry|exit|amount
    public String toRecord() {
        String exit = (exitTime == null) ? "" : exitTime.toString();
        return String.join("|", ticketId, vehicle.getPlateNumber(), vehicle.getVehicleType(),
                entryTime.toString(), exit, String.valueOf(amountPaid));
    }

    //reads one saved line
    public static ParkingTicket fromRecord(String line) throws InvalidPlateException {
        String[] p = line.split("\\|", -1);
        ParkingTicket t;
        if (p.length == 6) {
            Vehicle v = Vehicle.create(p[2], p[1]);
            t = new ParkingTicket(p[0], v, LocalDateTime.parse(p[3]));
            if (!p[4].isEmpty()) {
                t.exitTime = LocalDateTime.parse(p[4]);
            }
            t.amountPaid = Double.parseDouble(p[5]);
        } else if (p.length == 5) {
            Vehicle v = Vehicle.create(p[1], p[0]);
            t = new ParkingTicket(v, LocalDateTime.parse(p[2]));
            if (!p[3].isEmpty()) {
                t.exitTime = LocalDateTime.parse(p[3]);
            }
            t.amountPaid = Double.parseDouble(p[4]);
        } else {
            throw new IllegalArgumentException("Bad record: " + line);
        }
        return t;
    }
}
