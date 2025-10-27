package ProblemSet_7b;

public class Test {
    public static void main(String[] args) {
        // Create some module objects
        Module module1 = new Module("COM10255");
        Module module2 = new Module("COM1026");
        Module module3 = null;

        // Create a student object
        Student student = new Student("stella Kazamia", "12345");

        // Add modules to the student
        student.addModuleList(module1);
        student.addModuleList(module2);
        student.addModuleList(module3);
        student.addModuleList(module1); 

        // Print the student's modules
        System.out.println(student.printModules());  // Output: COM1025, COM1026, COM1027
        System.out.println(student.getName());
    }
}
