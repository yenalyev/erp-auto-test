package com.erp.utils.helpers;

import com.erp.utils.SshTunnelManager;
import com.erp.utils.TestcontainersManager;
import com.erp.utils.config.ConfigProvider;
import lombok.extern.slf4j.Slf4j;

import java.sql.*;

@Slf4j
public class DatabaseHelper {

    private static final int VALIDATION_TIMEOUT_SECONDS = 3;

    private Connection connection;
    private final String jdbcUrl;
    private final String username;
    private final String password;
    private SshTunnelManager sshTunnelManager;
    private boolean closed;

    public DatabaseHelper() {
        String profile = System.getProperty("env", "local");

        if ("local".equals(profile) && Boolean.getBoolean("use.docker")) {
            if (TestcontainersManager.isRunning()) {
                this.jdbcUrl = TestcontainersManager.getDatabaseUrl();
                this.username = TestcontainersManager.getDatabaseUsername();
                this.password = TestcontainersManager.getDatabasePassword();
            } else {
                throw new IllegalStateException("Testcontainers not started for local profile");
            }
        } else {
            this.username = ConfigProvider.getDbUsername();
            this.password = ConfigProvider.getDbPassword();
            this.jdbcUrl = ConfigProvider.getDbUrl();

            if (ConfigProvider.isSshEnabled()) {
                sshTunnelManager = new SshTunnelManager();
            }
        }

        log.info("DatabaseHelper initialized");
        log.debug("   JDBC URL: {}", maskPassword(jdbcUrl));

        try {
            connect();
        } catch (RuntimeException e) {
            closeConnection();
            throw e;
        }
    }

    private void connect() {
        try {
            Class.forName("org.postgresql.Driver");
            String connectionUrl = sshTunnelManager == null ? jdbcUrl : sshTunnelManager.open(jdbcUrl);
            connection = DriverManager.getConnection(connectionUrl, username, password);
            log.info("✅ Database connection established");
        } catch (ClassNotFoundException e) {
            log.error("❌ PostgreSQL Driver not found", e);
            throw new RuntimeException("PostgreSQL Driver not found", e);
        } catch (SQLException e) {
            log.error("❌ Failed to connect to database: {}", e.getMessage());
            throw new RuntimeException("Database connection failed", e);
        }
    }

    /**
     * Validates that the connection is alive by executing {@code SELECT 1}.
     *
     * @return {@code true} if the database responded; {@code false} otherwise
     */
    public boolean ping() {
        try (Statement st = connection.createStatement();
             ResultSet rs = st.executeQuery("SELECT 1")) {
            boolean alive = rs.next();
            log.debug("DB ping: {}", alive ? "OK" : "no rows returned");
            return alive;
        } catch (SQLException e) {
            log.warn("DB ping failed: {}", e.getMessage());
            return false;
        }
    }

    public ResultSet executeQuery(String sql) throws SQLException {
        Statement statement = connection.createStatement();
        return statement.executeQuery(sql);
    }

    public int executeUpdate(String sql) throws SQLException {
        Statement statement = connection.createStatement();
        return statement.executeUpdate(sql);
    }

    public synchronized void closeConnection() {
        closed = true;
        try {
            closeJdbcConnection();
        } finally {
            if (sshTunnelManager != null) {
                sshTunnelManager.close();
                sshTunnelManager = null;
            }
        }
    }

    private void closeJdbcConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                log.info("Database connection closed");
            }
        } catch (SQLException e) {
            log.error("Failed to close connection: {}", e.getMessage());
        }
    }

    /**
     * Validates or replaces the connection before an independent read or setup. Callers own any
     * subsequent transaction on the returned connection. This method never replays statements.
     */
    public synchronized Connection getValidatedConnection() throws SQLException {
        if (closed) {
            throw new SQLException("Database helper has been closed", "08003");
        }
        if (connection != null && !connection.isClosed()) {
            if (!connection.getAutoCommit()) {
                throw new SQLException("Use the current connection while an explicit transaction is open", "25001");
            }
            if (connection.isValid(VALIDATION_TIMEOUT_SECONDS)) {
                return connection;
            }
        }
        log.info("Reopening JDBC connection before an independent database operation");
        closeJdbcConnection();
        connect();
        return connection;
    }

    public Connection getConnection() {
        return connection;
    }

    private String maskPassword(String url) {
        if (url == null) return "null";
        return url.replaceAll("password=[^&;]*", "password=****");
    }
}
