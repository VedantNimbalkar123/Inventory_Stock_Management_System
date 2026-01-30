package utility;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBUtility {
	private static Connection con;

    public static Connection getConnection() throws Exception {

        if (con == null) {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/inventory_db",
                "root",
                "Root"
            );
        }
        return con;
    }
}