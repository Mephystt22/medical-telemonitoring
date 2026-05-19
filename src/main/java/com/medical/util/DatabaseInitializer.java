package com.medical.util;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Logger;

/**
 * Runs once when the application starts.
 * If the database tables are empty, loads data.sql automatically.
 * This means simulation data ships with the WAR — no manual SQL needed.
 */
@WebListener
public class DatabaseInitializer implements ServletContextListener {

    private static final Logger log = Logger.getLogger(DatabaseInitializer.class.getName());

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        log.info("DatabaseInitializer: checking database state...");

        try {
            if (isDatabaseEmpty()) {
                log.info("DatabaseInitializer: tables are empty, loading simulation data...");
                loadSqlFile("data.sql");
                log.info("DatabaseInitializer: simulation data loaded successfully.");
            } else {
                log.info("DatabaseInitializer: data already present, skipping.");
            }
        } catch (Exception e) {
            // Log but don't crash the app — DB init failure is non-fatal
            log.warning("DatabaseInitializer: could not load simulation data: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        // Nothing to do on shutdown
    }

    /**
     * Returns true if all four main tables are empty.
     */
    private boolean isDatabaseEmpty() throws SQLException {
        String sql = "SELECT " +
                "(SELECT COUNT(*) FROM patient) + " +
                "(SELECT COUNT(*) FROM doctor) + " +
                "(SELECT COUNT(*) FROM measurement) + " +
                "(SELECT COUNT(*) FROM alert) AS total";

        Connection conn = null;
        Statement  stmt = null;
        ResultSet  rs   = null;

        try {
            conn = DBUtil.getConnection();
            stmt = conn.createStatement();
            rs   = stmt.executeQuery(sql);
            if (rs.next()) {
                return rs.getInt("total") == 0;
            }
        } finally {
            DBUtil.close(conn, stmt, rs);
        }

        return true;
    }

    /**
     * Reads a .sql file from the classpath and executes each statement.
     * Skips blank lines and comment lines (-- ...).
     */
    private void loadSqlFile(String filename) throws SQLException, IOException {
        InputStream in = getClass().getClassLoader().getResourceAsStream(filename);

        if (in == null) {
            throw new IOException("SQL file not found on classpath: " + filename);
        }

        Connection conn = null;
        Statement  stmt = null;

        try {
            conn = DBUtil.getConnection();
            stmt = conn.createStatement();

            StringBuilder current = new StringBuilder();

            try (BufferedReader reader = new BufferedReader(new InputStreamReader(in, "UTF-8"))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    String trimmed = line.trim();

                    // Skip blank lines and full-line comments
                    if (trimmed.isEmpty() || trimmed.startsWith("--")) {
                        continue;
                    }

                    current.append(" ").append(trimmed);

                    // Execute when we hit end of statement
                    if (trimmed.endsWith(";")) {
                        String sql = current.toString().trim();
                        if (!sql.isEmpty() && !sql.equals(";")) {
                            try {
                                stmt.execute(sql);
                            } catch (SQLException e) {
                                log.warning("DatabaseInitializer: skipping failed statement: "
                                        + e.getMessage());
                            }
                        }
                        current.setLength(0);
                    }
                }
            }

        } finally {
            DBUtil.close(null, stmt, null);
            DBUtil.close(conn);
        }
    }
}
