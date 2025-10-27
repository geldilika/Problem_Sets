package ProblemSet_7a;

public class Test {
    public static void main(String[] args) {
        Module module1 = new Module("COM1027"); // Valid name
        Module module2 = new Module("com1027"); // Invalid name
        Module module3 = new Module("BIO123");  // Invalid name

        System.out.println("Module 1 Name: " + module1.getName()); // Should print "COM1027"
        System.out.println("Module 2 Name: " + module2.getName()); // Should print "Error"
        System.out.println("Module 3 Name: " + module3.getName()); // Should print "Error"
    }
}
