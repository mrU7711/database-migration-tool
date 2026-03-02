package com.dataeng;

import java.util.*;

public class MigrationRunner {
    private final DatabaseConnection db;
    private final MigrationHistory history;

    public MigrationRunner(DatabaseConnection db) {
        this.db = db;
        this.history = new MigrationHistory(db);
    }

    public int migrate(List<Migration> migrations) throws Exception {
        history.createHistoryTable();
        Set<String> applied = history.getAppliedVersions();
        Collections.sort(migrations);
        int count = 0;
        for (Migration m : migrations) {
            if (!applied.contains(m.getVersion())) {
                System.out.println("Applying: " + m);
                db.execute(m.getSql());
                history.recordMigration(m.getVersion(), m.getDescription());
                count++;
            }
        }
        System.out.println("Applied " + count + " migration(s).");
        return count;
    }

    public void status(List<Migration> migrations) throws Exception {
        history.createHistoryTable();
        Set<String> applied = history.getAppliedVersions();
        System.out.println("Migration Status:");
        for (Migration m : migrations) {
            String status = applied.contains(m.getVersion()) ? "[APPLIED]" : "[PENDING]";
            System.out.println("  " + status + " " + m);
        }
    }
}
