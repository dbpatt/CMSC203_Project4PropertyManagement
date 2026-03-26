/*
 * Class: CMSC203
 * Instructor: Grigoriy Grinberg
 * Description: Represents a management company that contains an array of Property objects.
 * Due: 03/30/2026
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
 * Print your Name here: Derrick Patterson
 */

public class ManagementCompany {

    public static final int MAX_PROPERTIES = 5;

    private String name;
    private String taxId;
    private Property[] properties;
    private int propertyCount;

    // Parameterized constructor
    public ManagementCompany(String name, String taxId) {
        this.name = name;
        this.taxId = taxId;
        this.properties = new Property[MAX_PROPERTIES];
        this.propertyCount = 0;
    }

    // Copy constructor
    public ManagementCompany(ManagementCompany otherCompany) {
        this.name = otherCompany.getName();
        this.taxId = otherCompany.getTaxId();
        this.propertyCount = otherCompany.getPropertyCount();
        this.properties = new Property[MAX_PROPERTIES];
        for (int i = 0; i < propertyCount; i++) {
            this.properties[i] = new Property(otherCompany.getProperty(i));
        }
    }

    // Add property
    public int addProperty(Property p) {
        if (propertyCount == MAX_PROPERTIES)
            return -1;
        properties[propertyCount] = new Property(p);
        propertyCount++;
        return propertyCount - 1;
    }

    // Total rent
    public double totalRent() {
        double total = 0.0;
        for (int i = 0; i < propertyCount; i++) {
            total += properties[i].getRentAmount();
        }
        return total;
    }

    // Getters
    public int getPropertyCount() { return propertyCount; }
    public Property getProperty(int index) { return properties[index]; }
    public String getName() { return name; }
    public String getTaxId() { return taxId; }

    // toString
    @Override
    public String toString() {
        String result = "Management Company: " + name + "\nTax ID: " + taxId + "\nProperties:\n";
        for (int i = 0; i < propertyCount; i++) {
            result += properties[i].toString() + "\n";
        }
        result += "Total Rent: " + totalRent();
        return result;
    }
}