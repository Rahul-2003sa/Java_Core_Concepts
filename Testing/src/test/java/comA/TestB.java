package comA;
import org.junit.Before;
import org.junit.After;
import org.junit.BeforeClass;
import org.junit.AfterClass;
import org.junit.Ignore;
import static org.junit.Assert.*;

import org.junit.*;
import java.io.*;

public class TestB {

    private Clerk clerk;
    private Developer dev;
    private Tester tester;
    private Manager manager;

    private static ByteArrayOutputStream outContent;

    @BeforeClass
    public static void setupBeforeClass() {
        outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
    }

    @Before
    public void setUp() {
        clerk = new Clerk(101, "Alice", 25, 20000);
        dev = new Developer(102, "Bob", 30, 50000);
        tester = new Tester(103, "Charlie", 28, 30000);
        manager = new Manager(104, "David", 40, 80000);
        outContent.reset();
    }

    @Test
    public void testClerkRaiseSalary() {
        clerk.raisesalary(5000);
        assertEquals(25000, clerk.salary, 0.01);
    }

    @Test
    public void testDeveloperRaiseSalary() {
        dev.raisesalary(10000);
        assertEquals(60000, dev.salary, 0.01);
    }

    @Test
    public void testTesterRaiseSalary() {
        tester.raisesalary(3000);
        assertEquals(33000, tester.salary, 0.01);
    }

    @Test
    public void testManagerRaiseSalary() {
        manager.raisesalary(20000);
        assertEquals(100000, manager.salary, 0.01);
    }

    @Test
    public void testDisplayOutputsCorrectInfo() {
        clerk.display();
        String output = outContent.toString();
        assertTrue(output.contains("Alice"));
        assertTrue(output.contains("Clerk"));
    }

    @Ignore("This feature is not implemented yet")
    @Test
    public void testFutureFeature() {
        fail("This test should be ignored");
    }

    @After
    public void tearDown() { }

    @AfterClass
    public static void cleanupAfterClass() { }
}
