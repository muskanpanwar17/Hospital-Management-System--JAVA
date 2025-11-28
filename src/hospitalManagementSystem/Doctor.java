package hospitalManagementSystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Doctor {
    private Connection connection;

    public Doctor(Connection connection) {
        this.connection = connection;

    }

    public void viewdoctor() {
        String query = "select * from doctor";
        try {
            PreparedStatement ps = connection.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            System.out.println("doctor:");
            System.out.println("+-----------+----------------+--------------------+");
            System.out.println("|Doctor ID | Name          | Specialization      |");
            System.out.println("+-----------+----------------+--------------------+");
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String specialization = rs.getString("specialization");
                System.out.printf("| %-11s | %-14s | %-16s|\n", id, name, specialization);
                System.out.println("+-----------+----------------+--------------------+");
            }
        } catch (Exception e) {
            e.printStackTrace();

        }
    }

    public boolean getdoctorById(int id) {
        String query = "select * from doctor where id=?";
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
