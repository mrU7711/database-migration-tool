# Database Migration Tool

A Java database schema migration and versioning tool supporting SQL-based migrations with rollback, status tracking, and validation.

## Project Structure

```
database-migration-tool/
├── src/main/java/com/dataeng/
│   ├── Main.java
│   ├── Migration.java
│   ├── MigrationRunner.java
│   ├── MigrationLoader.java
│   ├── DatabaseConnection.java
│   └── MigrationHistory.java
├── src/test/java/com/dataeng/
│   ├── MigrationRunnerTest.java
│   └── MigrationLoaderTest.java
├── config/migrations/
│   ├── 001_create_users.sql
│   ├── 002_create_orders.sql
│   └── 003_add_user_role.sql
├── pom.xml
└── README.md
```

## Building

```bash
mvn compile
mvn test
```

## Usage

```bash
mvn exec:java -Dexec.mainClass=com.dataeng.Main -- migrate
mvn exec:java -Dexec.mainClass=com.dataeng.Main -- status
```

## Features

- Sequential SQL migration execution
- Migration history tracking
- Status reporting
- Idempotent execution

## License

MIT License
