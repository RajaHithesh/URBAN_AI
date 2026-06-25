

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static final String URL =
            "jdbc:postgresql://localhost:7000/urbanai_db";

    private static final String USER =
            "postgres";

    private static final String PASSWORD =
            "admin123";

    public static Connection getConnection() {

        try {

            Class.forName("org.postgresql.Driver");

            System.out.println("Trying PostgreSQL Connection...");

            Connection conn =
                    DriverManager.getConnection(
                            URL,
                            USER,
                            PASSWORD);

            System.out.println("PostgreSQL Connection Successful");

            return conn;

        } catch(Exception e) {

            System.out.println("Database Connection Failed");

            e.printStackTrace();
        }

        return null;
    }
}
