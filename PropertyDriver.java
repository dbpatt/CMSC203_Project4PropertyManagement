/*
 * Class: CMSC203
 * Instructor: Grigoriy Grinberg
 * Description: Console driver that creates a ManagementCompany, adds properties, and displays company info.
 * Due: 03/30/2026
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
 * Print your Name here: Derrick Patterson
 */

public class PropertyDriver {

    public static void main(String[] args) {

        // Create ManagementCompany
        ManagementCompany mc = new ManagementCompany("Campus Realty", "123-45-6789");

        // Create properties using parameterized constructor
        Property p1 = new Property("Apt 1", "Rockville", 1200.0, "Bob");
        Property p2 = new Property("Apt 2", "Silver Spring", 1500.0, "Carol");
        Property p3 = new Property("Apt 3", "Bethesda", 1800.0, "Dave");

        // Create property using copy constructor
        Property p4 = new Property(p1);

        // Add properties to management company
        mc.addProperty(p1);
        mc.addProperty(p2);
        mc.addProperty(p3);
        mc.addProperty(p4);

        // Display company info
        System.out.println(mc.toString());
    }
}