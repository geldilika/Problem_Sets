package ProblemSet_7c;

import java.util.ArrayList;
import java.util.List;

public class Test {
    public static void main(String[] args) {
        // Create some modules
        Module module1 = new Module("COM1025");
        Module module2 = new Module("COM1026");
        Module module3 = new Module("COM1027");

        // Create a student and assign modules
        Student student1 = new Student("John Doe", "12345");
        List<Module> modules = new ArrayList<>();
        modules.add(module1);
        modules.add(module2);
        modules.add(module3);

        // Create the StudentTracker and add the student with modules
        StudentTracker tracker = new StudentTracker();
        tracker.addStudent(student1, modules);

        // Print all students
        System.out.println(tracker.printStudents());

        // Print modules for a specific URN
        System.out.println(tracker.printModules(12345));  // Print modules for student with URN 12345
    }
}

