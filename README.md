# Condominium Parking Management System

A console-based Java program that helps a condominium guard manage parking. The guard registers entering vehicles, records exits, calculates parking fees by vehicle type and duration, searches for parked vehicles, and saves a daily summary. The program runs in the IntelliJ IDEA terminal and stores its records in a plain text file.

This is an OOP-Java project (Instructor: DLSANCHEZ).

## Features

- Register an entering vehicle with its plate number, type (car, motorcycle, or truck), and entry time
- Record a vehicle exit, with the fee calculated from vehicle type and hours parked (rounded up, minimum one hour)
- View all currently parked vehicles
- Search for a parked vehicle by plate number
- Daily summary report, saved to a text file for printing
- Each entry and exit is saved right away, and all records are saved when the program exits
- Clear error messages for invalid input

## Plate Number Rule

A plate number must have exactly 3 letters and 3 digits, in any order. Examples: ABC123, A1B2C3, ab123c. Letters are converted to uppercase. Plates with dashes or other characters are rejected.

## Requirements

- Java 17 or later
- IntelliJ IDEA, or another Java IDE

## How to Run

1. Create a new Java project in IntelliJ IDEA.
2. Copy all the .java files into the src folder.
3. Open Main.java and click Run.

The program creates parking_data.txt in the project folder when it first saves. Daily summaries are saved as daily_summary_YYYY-MM-DD.txt in the same folder.

## Using the Menu

Main menu:

- 1: Guard Menu
- 0: Exit (saves all records and closes the program)

Guard menu:

- 1: Register Entering Vehicle
- 2: Record Vehicle Exit
- 3: View Parked Vehicles
- 4: Search by Plate Number
- 5: Daily Summary Report
- 0: Back to the main menu

Always exit from the main menu with 0. Closing the window directly skips the final save. Entries and exits are saved as they happen, so they are kept even then.

## Data File Format

Each line in parking_data.txt is one ticket, in this order:

ticketId|plate|type|entryTime|exitTime|amountPaid

Example:

00001|ABC123|Car|2026-12-09T14:40|2026-12-09T17:10|120.0

An empty exit time means the vehicle is still parked.

## Project Structure

- Main.java: starts the program
- ConsoleMenu.java: shows the menus and reads the guard's input
- ParkingLot.java: manages parked vehicles, exits, searches, and reports
- ParkingTicket.java: one parking session, from entry to exit
- ParkingDataFile.java: saves and loads parking_data.txt
- Vehicle.java: abstract parent class, with plate validation
- Car.java, Motorcycle.java, Truck.java: vehicle types with their own fee rates
- Reportable.java: interface for reports
- InvalidPlateException.java, InvalidTimeException.java: custom exceptions for invalid input

## Fee Rates

These are the placeholder rates in the code:

- Car: 35.00 per hour
- Motorcycle: 15.00 per hour
- Truck: 45.00 per hour

To change the rates, edit the RATE_PER_HOUR constant in each vehicle class.

## Object-Oriented Concepts

- Encapsulation: private fields with getters, read-only ticket lists, and plate validation in the constructor
- Inheritance: Car, Motorcycle, and Truck extend Vehicle
- Polymorphism: each vehicle overrides calculateFee() and getVehicleType(); Vehicle.create() returns the correct subclass; enterVehicle is overloaded
- Abstraction: Vehicle is an abstract class, and Reportable is an interface implemented by ParkingLot
- Exception handling: try, catch, and finally for file access and user input, with custom exceptions for invalid plates and times

## Limitations

- One terminal session at a time, with no login or multiple users
- Only three vehicle types
- Fixed hourly rates set in the code
- Cash payments only
- No network access, mobile app, or web interface
- Single gate only

## Authors

Thea Faye I. Caballes
