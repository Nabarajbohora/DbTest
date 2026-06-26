import java.sql.*;

public class TestConnection {
    public static void main(String[] args) {
        try {
            Class.forName("org.postgresql.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:postgresql://localhost:5433/tutdb",
                    "postgres",
                    "root"
            );

            System.out.println("Connected Successfully!");

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM students");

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
