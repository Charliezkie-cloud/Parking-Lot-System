Condominium Parking Management System

A console-based Java program that helps a condominium guard manage parking. The guard registers entering vehicles, records exits, calculates parking fees by vehicle type and duration, searches for parked vehicles, and saves a daily summary. The program runs in the IntelliJ IDEA terminal and stores its records in a plain text file.

Built as an OOP-Java project.

Features
Register an entering vehicle with its plate number, type (car, motorcycle, or truck), and entry time
Record a vehicle exit, with automatic fee calculation based on vehicle type and hours parked (rounded up, minimum one hour)
View all currently parked vehicles
Search for a parked vehicle by plate number
Daily summary report: vehicles served by type and total fees collected, saved to a text file for printing
Saves each entry and exit right away, and saves all records when the program exits
Input validation with clear error messages
Plate Number Rule
*A plate number must have exactly 3 letters and 3 digits, in any order. Examples: ABC123, A1B2C3, ab123c. Letters are converted to uppercase. Plates with dashes or any other characters are rejected.

Requirements
Java 17 or later
IntelliJ IDEA (or any Java IDE, or the command line)
How to Run
Create a new Java project in IntelliJ IDEA.
Copy all the .java files into the src folder.
Open Main.java and click Run.
*The program creates parking_data.txt in the project folder the first time it saves. Daily summaries are saved as daily_summary_YYYY-MM-DD.txt in the same folder.


Using the Menu

Main menu
1 Guard Menu
0 Exit (saves all records and closes the program)

Guard menu
1 Register Entering Vehicle
2 Record Vehicle Exit
3 View Parked Vehicles
4 Search by Plate Number
5 Daily Summary Report
0 Back to the main menu
*Always exit from the main menu with 0. Closing the window directly skips the final save. Entries and exits are saved as they happen, so they are kept even then.


Data File Format
Each line in parking_data.txt is one ticket:
ticketId|plate|type|entryTime|exitTime|amountPaid
00001|ABC123|Car|2026-12-09T14:40|2026-12-09T17:10|120.0

Project Structure
File	                                                     Purpose
Main.java ------------------------------------------------ Starts the program
ConsoleMenu.java ----------------------------------------- Shows the menus and reads the guard's input
ParkingLot.java ------------------------------------------ Manages parked vehicles, exits, searches, and reports
ParkingTicket.java --------------------------------------- One parking session, from entry to exit
ParkingDataFile.java ------------------------------------- Saves and loads parking_data.txt
Vehicle.java --------------------------------------------- Abstract parent class, with plate validation
Car.java, Motorcycle.java, Truck.java -------------------- Vehicle types with their own fee rates
Reportable.java ------------------------------------------ Interface for reports
InvalidPlateException.java, InvalidTimeException.java ---- Custom exceptions for invalid input

Fee Rates
Vehicle	Rate per hour
Car ----------	35.00
Motorcycle ---	15.00
Truck --------	45.00

Object-Oriented Concepts
Encapsulation: private fields with getters; read-only ticket lists; plate validation in the constructor
Inheritance: Car, Motorcycle, and Truck extend Vehicle
Polymorphism: each vehicle overrides calculateFee() and getVehicleType(); Vehicle.create() returns the correct subclass; enterVehicle is overloaded
Abstraction: Vehicle is an abstract class; Reportable is an interface implemented by ParkingLot
Exception handling: try, catch, and finally for file access and user input, with custom exceptions for invalid plates and times

Limitations
One terminal session at a time; no login or multiple users
Only three vehicle types
Fixed hourly rates set in the code
Cash payments only; no payment system
No network access, mobile app, or web interface
Single gate only

Authors
Thea Faye I. Caballes
