import java.sql.*;

public class TestConnection {
    public static void main(String[] args) {
        try {
            Class.forName("org.postgresql.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:postgresql://localhost:5432/tutdb",
                    "postgres",
                    "your_password"
            );

            System.out.println("Connected Successfully!");

            // Create statement
            Statement st = con.createStatement();

            // Execute SELECT query
            ResultSet rs = st.executeQuery("SELECT * FROM students");

            // Print results
            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("name") + " | " +
                                rs.getInt("roll_no")
                );
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
