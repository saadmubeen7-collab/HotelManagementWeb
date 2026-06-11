package com.hotelmanagement.config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import java.sql.Connection;
import java.sql.SQLException;

/**
 * DBConnection now provides pooled connections via HikariCP.
 */
public class DBConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/hotel_management_system";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "";

    private static final HikariDataSource dataSource;

    static {
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl(URL);
        config.setUsername(USERNAME);
        config.setPassword(PASSWORD);
        config.setDriverClassName("com.mysql.cj.jdbc.Driver");

        // Pool tuning - lowered for development practice project
        config.setMaximumPoolSize(5); // reduced from 10 for local/dev
        config.setMinimumIdle(1);
        config.setPoolName("HikariCP-Pool");
        config.setAutoCommit(true);

        // Optional: keepalive / timeouts
        config.setConnectionTimeout(30000); // 30s
        config.setIdleTimeout(600000); // 10m
        config.setMaxLifetime(1800000); // 30m

        // Development-only: help detect connection leaks quickly
        config.setLeakDetectionThreshold(2000); // 2s

        dataSource = new HikariDataSource(config);
        System.out.println("HikariCP pool initialized: " + config.getPoolName() + ", maxPoolSize=" + config.getMaximumPoolSize());
    }

    public static Connection getConnection() throws SQLException {
        return dataSource.getConnection();
    }

    public static void shutdown() {
        if (dataSource != null && !dataSource.isClosed()) {
            dataSource.close();
            System.out.println("HikariCP pool closed");
        }
    }

    /**
     * Expose the DataSource so other components (e.g. JPA) can reuse the same pool.
     */
    public static HikariDataSource getDataSource() {
        return dataSource;
    }
}