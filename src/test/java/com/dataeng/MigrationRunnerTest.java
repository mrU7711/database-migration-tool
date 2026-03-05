package com.dataeng;

import org.junit.Test;
import static org.junit.Assert.*;
import java.util.*;

public class MigrationRunnerTest {
    @Test
    public void testMigrationSorting() {
        Migration m1 = new Migration("001", "first", "CREATE TABLE t1 (id INT)");
        Migration m2 = new Migration("002", "second", "CREATE TABLE t2 (id INT)");
        List<Migration> list = new ArrayList<>(Arrays.asList(m2, m1));
        Collections.sort(list);
        assertEquals("001", list.get(0).getVersion());
    }

    @Test
    public void testMigrationToString() {
        Migration m = new Migration("001", "create users", "SQL");
        assertTrue(m.toString().contains("001"));
        assertTrue(m.toString().contains("create users"));
    }
}
