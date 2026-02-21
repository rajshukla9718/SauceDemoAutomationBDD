package support;

import utils.ConfigReader;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DbUtils {

    private static Connection createConnection() throws SQLException {
        return DriverManager.getConnection(
                ConfigReader.get("db.url"),
                ConfigReader.get("db.user"),
                ConfigReader.get("db.password")
        );
    }

    public static List<List<String>> executeQuery(String query) {

        List<List<String>> results = new ArrayList<>();

        try (
                Connection connection = createConnection();
                Statement statement = connection.createStatement();
                ResultSet resultSet = statement.executeQuery(query)
        ) {

            int columnCount = resultSet.getMetaData().getColumnCount();

            while (resultSet.next()) {
                List<String> row = new ArrayList<>();
                for (int i = 1; i <= columnCount; i++) {
                    row.add(resultSet.getString(i));
                }
                results.add(row);
            }

        } catch (SQLException e) {
            throw new RuntimeException("DB Query Execution Failed: " + e.getMessage(), e);
        }

        return results;
    }

    public static int executeUpdate(String query) {

        try (
                Connection connection = createConnection();
                Statement statement = connection.createStatement()
        ) {
            return statement.executeUpdate(query);

        } catch (SQLException e) {
            throw new RuntimeException("DB Update Failed: " + e.getMessage(), e);
        }
    }

    // Retry mechanism for eventual consistency
    public static List<List<String>> executeQueryWithRetry(String query, int retries, int waitMillis) {

        int attempt = 0;
        while (attempt < retries) {
            List<List<String>> result = executeQuery(query);

            if (!result.isEmpty()) {
                return result;
            }

            attempt++;
            try {
                Thread.sleep(waitMillis);
            } catch (InterruptedException ignored) {}
        }

        throw new RuntimeException("No DB record found after retries");
    }
}