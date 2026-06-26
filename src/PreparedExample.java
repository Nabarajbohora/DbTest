import java.sql.*;

public class PreparedExample {
    public static void main(String[] args) {
        try {
            Connection con = DriverManager.getConnection(
                    "jdbc:postgresql://localhost:5433/tutdb",
                    "postgres", "root");

            String sql = "UPDATE students SET name=?, roll_no=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, "Ram");
            ps.setInt(2, 12);
            ps.setInt(3, 1);
            ps.executeUpdate();

            ps.executeUpdate();
            System.out.println("Record Inserted Successfully");

            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
