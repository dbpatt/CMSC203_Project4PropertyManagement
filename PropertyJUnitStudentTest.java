/*
 * Class: CMSC203
 * Instructor: Grigoriy Grinberg
 * Description: Student JUnit tests for the Property class.
 * Due: 03/30/2026
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
 * Print your Name here: Derrick Patterson
 */

import static org.junit.Assert.*;
import org.junit.Test;

public class PropertyJUnitStudentTest {

    @Test
    public void testDefaultConstructor() {
        Property p = new Property();
        assertEquals("", p.getPropertyName());
        assertEquals("", p.getCity());
        assertEquals(0.0, p.getRentAmount(), 0.001);
        assertEquals("", p.getOwner());
    }

    @Test
    public void testParameterizedConstructor() {
        Property p = new Property("The Blairs", "Silver Spring", 1700.0, "Blair Management");
        assertEquals("The Blairs", p.getPropertyName());
        assertEquals("Silver Spring", p.getCity());
        assertEquals(1700.0, p.getRentAmount(), 0.001);
        assertEquals("Blair Management", p.getOwner());
    }

    @Test
    public void testCopyConstructor() {
        Property p1 = new Property("Wilson Towers", "Oxon Hill", 1400.0, "Wilson Management");
        Property p2 = new Property(p1);
        assertEquals(p1.getPropertyName(), p2.getPropertyName());
        assertEquals(p1.getCity(), p2.getCity());
        assertEquals(p1.getRentAmount(), p2.getRentAmount(), 0.001);
        assertEquals(p1.getOwner(), p2.getOwner());
        assertNotSame(p1, p2);
    }

    @Test
    public void testSetters() {
        Property p = new Property();
        p.setPropertyName("Campus Gardens");
        p.setCity("College Park");
        p.setRentAmount(900.0);
        p.setOwner("Southern Management");
        assertEquals("Campus Gardens", p.getPropertyName());
        assertEquals("College Park", p.getCity());
        assertEquals(900.0, p.getRentAmount(), 0.001);
        assertEquals("Southern Management", p.getOwner());
    }

    @Test
    public void testToString() {
        Property p = new Property("The Enclave", "Silver Spring", 1600.0, "Grady Management");
        String result = p.toString();
        assertTrue(result.contains("The Enclave"));
        assertTrue(result.contains("Silver Spring"));
        assertTrue(result.contains("1600.0"));
        assertTrue(result.contains("Grady Management"));
    }
}