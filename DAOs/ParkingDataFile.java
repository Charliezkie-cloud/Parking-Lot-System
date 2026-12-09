package DAOs;

import Exceptions.InvalidPlateException;
import Models.ParkingLot;
import Models.ParkingTicket;

import java.io.*;

public class ParkingDataFile {
    private final String filePath;

    public ParkingDataFile(String filePath) {
        this.filePath = filePath;
    }

    public void save(ParkingLot lot) {
        PrintWriter out = null;

        try {
            out = new PrintWriter(new FileWriter(filePath));
            for (ParkingTicket t : lot.getActiveTickets()) {
                out.println(t.toRecord());
            }
            for (ParkingTicket t : lot.getHistory()) {
                out.println(t.toRecord());
            }
            System.out.println("[INFO] Data saved to " + filePath + ".");
        } catch (IOException e) {
            System.out.println("Could not save data: " + e.getMessage());
        } finally {
            if (out != null) {
                out.close();
            }
        }
    }

    public void load(ParkingLot lot) {
        File file = new File(filePath);
        if (!file.exists()) {
            System.out.println("[INFO] No saved data found. Starting with an empty lot.");
            return;
        }

        int count = 0;
        BufferedReader in = null;
        try {
            in = new BufferedReader(new FileReader(file));
            String line;
            while ((line = in.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                lot.restore(ParkingTicket.fromRecord(line));
                count++;
            }
            System.out.println("[INFO] Loading " + filePath + " ... " + count + " records restored.");
        } catch (IOException | RuntimeException | InvalidPlateException e) {
            System.out.println("[WARNING] Saved data could not be read: " + e.getMessage());
        } finally {
            try {
                if (in != null) {
                    in.close();
                }
            } catch (IOException ignored) {
            }
        }
    }
}
