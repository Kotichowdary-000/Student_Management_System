package sms;

import java.sql.*;


public class DbTable {

    public static void createTables() {
        try (Connection conn = DbConnection.getConnection();
             Statement st = conn.createStatement()) {

            String studentsTable = """
                CREATE TABLE IF NOT EXISTS students (
                    roll_number INT PRIMARY KEY,
                    name VARCHAR(50) NOT NULL
                )
            """;

            String gradesTable = """
                CREATE TABLE IF NOT EXISTS grades (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    roll_number INT,
                    course VARCHAR(50),
                    grade DOUBLE,
                    FOREIGN KEY (roll_number) REFERENCES students(roll_number)
                )
            """;

            st.executeUpdate(studentsTable);
            st.executeUpdate(gradesTable);

            System.out.println("Tables ready.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
