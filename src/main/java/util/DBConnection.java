package util;

import java.sql.DriverManager;
import java.sql.Connection;


public class DBConnection {
    private static final String url = "jdbc:mysql://localhost:3306/studentapp";
    private static final String user = "root";
    private static final String password = "123456";

    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            return DriverManager.getConnection(url, user, password);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}