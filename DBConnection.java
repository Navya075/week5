import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    public static Connection getConnection() {
        try {
            String url = "jdbc:mysql://localhost:3306/studentdb";
            String user = "root";
            String password = "vnr20242028@sql"; // 🔴 change this

            return DriverManager.getConnection(url, user, password);

        } catch (Exception e) {
            System.out.println("Connection Error: " + e);
        }
        return null;
    }
}