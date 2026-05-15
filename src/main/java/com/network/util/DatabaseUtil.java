package com.network.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Utility class to handle JDBC connections to the PostgreSQL database.
 */
public class DatabaseUtil {
    
    // IMPORTANT: Hardcoded fallback for the remote Render PostgreSQL database
    private static final String REMOTE_URL = "jdbc:postgresql://dpg-d7p51asm0tmc73d1tp5g-a:5432/packet_db_lvxf";
    private static final String REMOTE_USER = "packet_db_lvxf_user";
    private static final String REMOTE_PASS = "GvlxUvf2NuS3ayWW7lf0SVCxp1w5gPpE";

    private static final String URL = System.getenv("JDBC_URL") != null ? System.getenv("JDBC_URL") : REMOTE_URL;
    private static final String USER = System.getenv("JDBC_USER") != null ? System.getenv("JDBC_USER") : REMOTE_USER;
    private static final String PASS = System.getenv("JDBC_PASSWORD") != null ? System.getenv("JDBC_PASSWORD") : REMOTE_PASS;

    static {
        try {
            // Load PostgreSQL JDBC driver
            Class.forName("org.postgresql.Driver");
            initDatabase();
        } catch (ClassNotFoundException e) {
            System.err.println("Failed to load PostgreSQL Driver: " + e.getMessage());
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    private static void initDatabase() {
        try (Connection conn = getConnection(); Statement stmt = conn.createStatement()) {
            // Initialize the database table if it does not exist
            String sql = "CREATE TABLE IF NOT EXISTS packets (" +
                         "id SERIAL PRIMARY KEY, " +
                         "packet_id VARCHAR(50), " +
                         "packet_type VARCHAR(20), " +
                         "description TEXT" +
                         ")";
            stmt.execute(sql);
            
            // Add timestamp column if it doesn't exist
            String addColSql = "ALTER TABLE packets ADD COLUMN IF NOT EXISTS created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP";
            stmt.execute(addColSql);
            
            System.out.println("Database initialized successfully.");
        } catch (SQLException e) {
            System.err.println("Error initializing database (check if PostgreSQL is running): " + e.getMessage());
        }
    }
}
