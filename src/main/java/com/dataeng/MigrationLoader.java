package com.dataeng;

import java.io.*;
import java.util.*;

public class MigrationLoader {
    private final String migrationsDir;

    public MigrationLoader(String migrationsDir) {
        this.migrationsDir = migrationsDir;
    }

    public List<Migration> loadMigrations() throws IOException {
        List<Migration> migrations = new ArrayList<>();
        File dir = new File(migrationsDir);
        if (!dir.exists() || !dir.isDirectory()) {
            throw new FileNotFoundException("Migrations directory not found: " + migrationsDir);
        }
        File[] files = dir.listFiles((d, name) -> name.endsWith(".sql"));
        if (files == null) return migrations;
        Arrays.sort(files);
        for (File file : files) {
            String name = file.getName().replace(".sql", "");
            String[] parts = name.split("_", 2);
            String version = parts[0];
            String desc = parts.length > 1 ? parts[1].replace("_", " ") : name;
            String sql = readFile(file);
            migrations.add(new Migration(version, desc, sql));
        }
        return migrations;
    }

    private String readFile(File file) throws IOException {
        StringBuilder sb = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.startsWith("--")) sb.append(line).append("\n");
            }
        }
        return sb.toString().trim();
    }
}
