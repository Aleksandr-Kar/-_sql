package jm.task.core.jdbc.util;
import java.sql.*;


public class Util {
    // реализуйте настройку соеденения с БД

    public static final String url = "jdbc:postgresql://localhost:5432/postgres";
    public static final String user = "postgres";
    public static final String password = "кулш";

    public static Connection getConnection() {
        try {
        Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("✅ Подключено к PostgreSQL!");

            return conn;


        } catch (SQLException e) {
            System.err.println("❌ Ошибка подключения: " + e.getMessage());
            return null;
        }
    }


}
