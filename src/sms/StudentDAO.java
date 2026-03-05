package sms;

import java.sql.*;

public class StudentDAO {

    public void insertStudent(int roll, String name) {
        String sql = "INSERT INTO students (roll_number, name) VALUES (?, ?)";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, roll);
            ps.setString(2, name);
            ps.executeUpdate();

        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("Student already exists in DB.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void insertGrade(int roll, String course, double grade) {
        String sql = "INSERT INTO grades (roll_number, course, grade) VALUES (?, ?, ?)";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, roll);
            ps.setString(2, course);
            ps.setDouble(3, grade);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteStudent(int roll) {
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(
                     "DELETE FROM students WHERE roll_number = ?")) {

            ps.setInt(1, roll);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
