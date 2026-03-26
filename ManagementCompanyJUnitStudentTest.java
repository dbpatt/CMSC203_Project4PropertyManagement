/*
 * Class: CMSC203
 * Instructor: Grigoriy Grinberg
 * Description: Student JUnit tests for the ManagementCompany class.
 * Due: 03/30/2026
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
 * Print your Name here: Derrick Patterson
 */

import static org.junit.Assert.*;
import org.junit.Test;

public class ManagementCompanyJUnitStudentTest {

    @Test
    public void testAddPropertyAndCount() {
        ManagementCompany mc = new ManagementCompany("Campus Realty", "123-45-6789");
        mc.addProperty(new Property("The Blairs", "Silver Spring", 1700.0, "Blair Management"));
        mc.addProperty(new Property("Wilson Towers", "Oxon Hill", 1400.0, "Wilson Management"));
        assertEquals(2, mc.getPropertyCount());
    }

    @Test
    public void testTotalRent() {
        ManagementCompany mc = new ManagementCompany("Campus Realty", "123-45-6789");
        mc.addProperty(new Property("The Blairs", "Silver Spring", 1700.0, "Blair Management"));
        mc.addProperty(new Property("Wilson Towers", "Oxon Hill", 1400.0, "Wilson Management"));
        mc.addProperty(new Property("Campus Gardens", "College Park", 900.0, "Southern Management"));
        assertEquals(4000.0, mc.totalRent(), 0.001);
    }

    @Test
    public void testAddPropertyWhenFull() {
        ManagementCompany mc = new ManagementCompany("Campus Realty", "123-45-6789");
        for (int i = 0; i < ManagementCompany.MAX_PROPERTIES; i++) {
            mc.addProperty(new Property("Property " + i, "City", 1000.0, "Owner"));
        }
        int result = mc.addProperty(new Property("Extra", "City", 2000.0, "Owner X"));
        assertEquals(-1, result);
    }

    @Test
    public void testCopyConstructor() {
        ManagementCompany mc1 = new ManagementCompany("Campus Realty", "123-45-6789");
        mc1.addProperty(new Property("The Enclave", "Silver Spring", 1600.0, "Grady Management"));
        mc1.addProperty(new Property("The Chateau", "Hillandale", 2000.0, "Southern Management"));
        ManagementCompany mc2 = new ManagementCompany(mc1);
        assertEquals(mc1.getName(), mc2.getName());
        assertEquals(mc1.getTaxId(), mc2.getTaxId());
        assertEquals(mc1.getPropertyCount(), mc2.getPropertyCount());
        assertEquals(mc1.totalRent(), mc2.totalRent(), 0.001);
        assertNotSame(mc1.getProperty(0), mc2.getProperty(0));
    }

    @Test
    public void testTotalRentEmptyCompany() {
        ManagementCompany mc = new ManagementCompany("Campus Realty", "123-45-6789");
        assertEquals(0.0, mc.totalRent(), 0.001);
    }
}