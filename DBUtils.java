import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DBUtils {

    static Connection con;
    static Statement stmt;

    static {
        try {
            String url = "jdbc:mysql://localhost:3306/student_management";
            String user = "root";
            String pass = "lotaLelo123";   // add password if you set one

            con = DriverManager.getConnection(url, user, pass);
            stmt = con.createStatement();
            System.out.println("Database Connected Successfully");
        } catch (SQLException e) {
            System.out.println("DB connection error: " + e.getMessage());
        }
    }

    public static void executeUpdate(String query) {
        try {
            stmt.executeUpdate(query);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static ResultSet executeQuery(String query) {
        ResultSet rs = null;
        try {
            rs = stmt.executeQuery(query);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return rs;
    }
}


