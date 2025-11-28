package hospitalManagementSystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Patient {
    private Connection connection;
    private Scanner scanner;

    public Patient(Connection connection, Scanner scanner) {
        this.connection = connection;
        this.scanner = scanner;

    }

    public void addPatient() {
        System.out.println("enter patient name");
        String name = scanner.nextLine();
        System.out.println("enter patient age");
        int age = scanner.nextInt();
        scanner.nextLine(); // consume newline after nextInt
        System.out.println("enter patient Gender");
        String gender = scanner.nextLine();
        try {
            String query = "insert into patients (name, age, gender) values (?,?,?)";
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, gender);
            int AffectedRows = ps.executeUpdate();
            if (AffectedRows > 0) {
                System.out.println("Patient added successfully");
            } else {
                System.out.println("Failed to add patient");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public void viewPatients() {
        String query = "select * from patients";
        try {
            PreparedStatement ps = connection.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            System.out.println("Patients:");
            System.out.println("+-----------+----------------+---------+-----------+");
            System.out.println("|Patient ID | Name          | Age     | Gender      |");
            System.out.println("+-----------+----------------+---------+-----------+");
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                int age = rs.getInt("age");
                String gender = rs.getString("gender");
                System.out.printf("| %-11s | %-14s | %-7s | %-10s |\n", id, name, age, gender);
                System.out.println("+-----------+----------------+---------+-----------+");
            }
        } catch (Exception e) {
            e.printStackTrace();

        }
    }

    public boolean getPatientById(int id) {
        String query = "select * from patients where id=?";
        try {
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return true;
            } else {
                return false;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;

    }

}
