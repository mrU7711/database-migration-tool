package com.dataeng;

import java.sql.*;
import java.util.*;

public class MigrationHistory {
    private final DatabaseConnection db;

    public MigrationHistory(DatabaseConnection db) {
        this.db = db;
    }

    public void createHistoryTable() throws SQLException {
        db.execute("CREATE TABLE IF NOT EXISTS migration_history (" +
                   "version VARCHAR(20) PRIMARY KEY, " +
                   "description VARCHAR(255), " +
                   "applied_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)");
    }

    public Set<String> getAppliedVersions() throws SQLException {
        Set<String> versions = new HashSet<>();
        try (Statement stmt = db.getConnection().createStatement();
             ResultSet rs = stmt.executeQuery("SELECT version FROM migration_history")) {
            while (rs.next()) versions.add(rs.getString("version"));
        }
        return versions;
    }

    public void recordMigration(String version, String description) throws SQLException {
        try (PreparedStatement ps = db.getConnection().prepareStatement(
                "INSERT INTO migration_history (version, description) VALUES (?, ?)")) {
            ps.setString(1, version);
            ps.setString(2, description);
            ps.executeUpdate();
        }
    }
}
