package ProblemSet_7c;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StudentTracker {
    private List<Student> studentList;
    private Map<Integer, Student> moduleList;

    public StudentTracker() {
        this.studentList = new ArrayList<>();
        this.moduleList = new HashMap<>();
    }

    public void addStudent(Student s, List<Module> mList){
        studentList.add(s);

        for (int i=0; i < mList.size(); i++){
            s.addModuleList(mList.get(i));
        }

        initialiseMap();
    }

    public String printStudents() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < studentList.size(); i++) {
            Student student = studentList.get(i);
            sb.append("Name: " + student.getName());
            sb.append(", URN: " + student.getUrn());
            sb.append(", Modules: " + student.printModules());
            sb.append("\n");
        }
        return sb.toString();
    }

    private void initialiseMap(){
        for (int i = 0; i < studentList.size(); i++) {
            Student student = studentList.get(i);  // Get student at index i
            moduleList.put(Integer.parseInt(student.getUrn()), student);  // Put the URN and the Student object into the moduleList map
        }
    }

    public String printModules(int urn) {
        // Ensure the map is initialized with student data
        initialiseMap(); // Call initializeMap here to ensure moduleList is up to date
        
        Student student = moduleList.get(urn);  // Fetch the student by URN
        if (student != null) {
            return "URN " + urn + " is enrolled in: " + student.printModules();
        } else {
            return "No student found with URN " + urn;
        }
    }
}
