package com.klu.pfm.io;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.List;

public class CSVWriter {

    // Writes a CSV file with header and data
    public static void write(String filePath, String header, List<String[]> data) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(filePath))) {
            pw.println(header); // write header
            for (String[] row : data) {
                pw.println(String.join(",", row)); // join columns with comma
            }
        } catch (Exception e) {
            System.out.println("Error writing CSV: " + e.getMessage());
        }
    }
}
