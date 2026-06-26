import java.sql.*;

public class PreparedExample {
    public static void main(String[] args) {
        try {
            Connection con = DriverManager.getConnection(
                    "jdbc:postgresql://localhost:5433/tutdb",
                    "postgres", "root");

            String sql = "INSERT INTO students(name, email) VALUES (?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, "Ram");
            ps.setString(2, "ram@gmail.com");

            ps.executeUpdate();
            System.out.println("Record Inserted Successfully");

            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
