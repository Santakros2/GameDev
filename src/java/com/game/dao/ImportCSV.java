
package com.game.dao;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvValidationException;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.sql.*;


public class ImportCSV {
    public static void main(String args[]) throws FileNotFoundException, IOException, CsvValidationException{
        String jdbcURL = "jdbc:mysql://localhost:3306/gamedb";
        String username = "root";
        String password = "Admin@1234";
        String csvFilePath = "C:\\Users\\ACER\\Downloads\\output.csv";
        

       try (Connection conn = DriverManager.getConnection(jdbcURL, username, password);
             CSVReader reader = new CSVReader(new FileReader(csvFilePath))) {

            String[] data;
            reader.readNext(); // Skip header row

            while ((data = reader.readNext()) != null) {
                String sql = "INSERT INTO games (id, name, description, price, image_url) VALUES (?, ?, ?, ?, ?)";
                try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                    stmt.setString(1, data[0]);  // ID
                    stmt.setString(2, data[1]);  // Name
                    stmt.setString(3, data[8]);  // Description

                    // Handle price safely (check if empty)
                    double price = data[6].isEmpty() ? 0.0 : Double.parseDouble(data[6]);
                    stmt.setDouble(4, price);

                    stmt.setString(5, data[14]); // Image URL

                    stmt.executeUpdate();
                }
            }

            System.out.println("Data Imported Successfully!");
        } catch (SQLException | IOException | CsvValidationException e ) {
            e.printStackTrace();
        }
    }
}
