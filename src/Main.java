import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {

        String url = "jdbc:sqlserver://localhost;"
                + "instanceName=SQLEXPRESS;"
                + "databaseName=CarManagementDB;"
                + "integratedSecurity=true;"
                + "encrypt=true;"
                + "trustServerCertificate=true;";

        try (Connection connection =
                DriverManager.getConnection(url)) {

            System.out.println("SQL Server connection successful!");
            System.out.println("Connected to CarManagementDB!");

        } catch (SQLException e) {
            System.out.println("Connection failed!");
            e.printStackTrace();
        }
    }
}
