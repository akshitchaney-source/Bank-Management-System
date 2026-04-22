import java.sql.*;

public class DBconnection {
    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/bank_db",
                "root",
                "AkshitChaney@7464"
            );
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}