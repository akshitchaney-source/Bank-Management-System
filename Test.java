import java.sql.*;

public class Test {
    public static void main(String[] args) {
        try {
            // Step 1: Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Step 2: Create Connection
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/bank_db",
                "root",
                "AkshitChaney@7464"
            );

            // Step 3: Check connection
            if (con != null) {
                System.out.println("Connected Successfully!");
            }

            // Step 4: Close connection
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}