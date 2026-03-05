package com.dataeng;

import org.junit.Test;
import static org.junit.Assert.*;
import java.io.FileNotFoundException;
import java.util.List;

public class MigrationLoaderTest {
    @Test
    public void testLoadFromExistingDir() throws Exception {
        MigrationLoader loader = new MigrationLoader("config/migrations");
        List<Migration> migrations = loader.loadMigrations();
        assertEquals(3, migrations.size());
    }

    @Test(expected = FileNotFoundException.class)
    public void testLoadFromMissingDir() throws Exception {
        new MigrationLoader("nonexistent").loadMigrations();
    }
}
