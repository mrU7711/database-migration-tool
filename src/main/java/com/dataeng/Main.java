package com.dataeng;

import java.util.List;

public class Main {
    public static void main(String[] args) throws Exception {
        String dbUrl = "jdbc:sqlite:migrations.db";
        String migrationsDir = "config/migrations";
        String command = args.length > 0 ? args[0] : "migrate";

        DatabaseConnection db = new DatabaseConnection(dbUrl);
        MigrationLoader loader = new MigrationLoader(migrationsDir);
        MigrationRunner runner = new MigrationRunner(db);
        List<Migration> migrations = loader.loadMigrations();

        switch (command) {
            case "migrate" -> runner.migrate(migrations);
            case "status" -> runner.status(migrations);
            default -> System.out.println("Usage: migrate | status");
        }
        db.close();
    }
}
