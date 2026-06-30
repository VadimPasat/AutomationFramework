package com.endava.automation.atf.database;

import lombok.extern.log4j.Log4j2;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


//Database helper utility for validating backend data state.
//Supports common SQL operations for test validation.

@Log4j2
public final class DatabaseHelper {

    private DatabaseHelper() {
    }

    //Get database connection based on environment configuration
    public static Connection getConnection(String jdbcUrl, String username, String password) throws SQLException {
        try {
            Connection conn = DriverManager.getConnection(jdbcUrl, username, password);
            log.info("Database connection established: {}", jdbcUrl);
            return conn;
        } catch (SQLException e) {
            log.error("Failed to establish database connection: {}", jdbcUrl, e);
            throw e;
        }
    }

    //Execute a SELECT query and return all rows as list of maps
    public static List<Map<String, Object>> queryAll(Connection conn, String sql, Object... params) {
        List<Map<String, Object>> results = new ArrayList<>();

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            setParameters(stmt, params);

            try (ResultSet rs = stmt.executeQuery()) {
                ResultSetMetaData metaData = rs.getMetaData();
                int columnCount = metaData.getColumnCount();

                while (rs.next()) {
                    Map<String, Object> row = new HashMap<>();
                    for (int i = 1; i <= columnCount; i++) {
                        row.put(metaData.getColumnName(i), rs.getObject(i));
                    }
                    results.add(row);
                }
            }

            log.debug("Query returned {} rows: {}", results.size(), sql);
        } catch (SQLException e) {
            log.error("Query failed: {}", sql, e);
            throw new RuntimeException("Database query failed", e);
        }

        return results;
    }

    //Execute a SELECT query and return single row as map
    public static Map<String, Object> querySingle(Connection conn, String sql, Object... params) {
        List<Map<String, Object>> results = queryAll(conn, sql, params);

        if (results.isEmpty()) {
            log.warn("Query returned no results: {}", sql);
            return null;
        }

        if (results.size() > 1) {
            log.warn("Query returned {} rows, expected 1: {}", results.size(), sql);
        }

        return results.get(0);
    }

    //Execute a SELECT query and return single value
    public static <T> T queryValue(Connection conn, Class<T> type, String sql, Object... params) {
        Map<String, Object> row = querySingle(conn, sql, params);

        if (row == null || row.isEmpty()) {
            return null;
        }

        Object value = row.values().iterator().next();
        return type.cast(value);
    }

    //Execute INSERT, UPDATE, or DELETE and return affected row count
    public static int execute(Connection conn, String sql, Object... params) {
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            setParameters(stmt, params);
            int affectedRows = stmt.executeUpdate();
            log.debug("Executed update: {} (affected {} rows)", sql, affectedRows);
            return affectedRows;
        } catch (SQLException e) {
            log.error("Update failed: {}", sql, e);
            throw new RuntimeException("Database update failed", e);
        }
    }

    //Check if a record exists
    public static boolean exists(Connection conn, String sql, Object... params) {
        Long count = queryValue(conn, Long.class,
                "SELECT COUNT(*) FROM (" + sql + ") AS subquery", params);
        return count != null && count > 0;
    }

    //Close connection safely
    public static void closeConnection(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
                log.debug("Database connection closed");
            } catch (SQLException e) {
                log.error("Error closing database connection", e);
            }
        }
    }

    //Helper method to set prepared statement parameters
    private static void setParameters(PreparedStatement stmt, Object... params) throws SQLException {
        for (int i = 0; i < params.length; i++) {
            stmt.setObject(i + 1, params[i]);
        }
    }

    //Execute query within transaction (auto-rollback if exception)
    public static <T> T executeInTransaction(Connection conn, TransactionCallback<T> callback) {
        boolean originalAutoCommit = false;
        try {
            originalAutoCommit = conn.getAutoCommit();
            conn.setAutoCommit(false);

            T result = callback.execute(conn);
            conn.commit();
            log.debug("Transaction committed successfully");
            return result;

        } catch (Exception e) {
            try {
                conn.rollback();
                log.warn("Transaction rolled back due to error", e);
            } catch (SQLException rollbackEx) {
                log.error("Error during rollback", rollbackEx);
            }
            throw new RuntimeException("Transaction failed", e);

        } finally {
            try {
                conn.setAutoCommit(originalAutoCommit);
            } catch (SQLException e) {
                log.error("Error restoring auto-commit", e);
            }
        }
    }

    //Functional interface for transaction callbacks
    @FunctionalInterface
    public interface TransactionCallback<T> {
        T execute(Connection conn) throws Exception;
    }
}

