package com.dataeng;

public class Migration implements Comparable<Migration> {
    private final String version;
    private final String description;
    private final String sql;

    public Migration(String version, String description, String sql) {
        this.version = version; this.description = description; this.sql = sql;
    }

    public String getVersion() { return version; }
    public String getDescription() { return description; }
    public String getSql() { return sql; }

    @Override
    public int compareTo(Migration other) {
        return this.version.compareTo(other.version);
    }

    @Override
    public String toString() {
        return String.format("Migration[%s: %s]", version, description);
    }
}
