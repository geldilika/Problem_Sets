package ProblemSet_7c;

import java.util.ArrayList;
import java.util.List;

public class Student {
    private String name;
    private String urn;
    private List<Module> moduleList;

    public Student(String name, String urn){
        int spaceIndex = -1;
        for (int i = 0; i < name.length(); i++) {
            if (name.charAt(i) == ' ') {
                spaceIndex = i;
                break;  // Stop when the first space is found
            }
        }

        // If spaceIndex is found, process the first and last name
        if (spaceIndex != -1) {
            // Extract the first name and last name parts
            String firstName = name.substring(0, spaceIndex);
            String lastName = name.substring(spaceIndex + 1);

            // Capitalize the first letter of the first name
            firstName = ("" + firstName.charAt(0)).toUpperCase() + firstName.substring(1).toLowerCase();

            // Capitalize the first letter of the last name
            lastName = ("" + lastName.charAt(0)).toUpperCase() + lastName.substring(1).toLowerCase();

            // Combine the first and last names
            this.name = firstName + " " + lastName;
        } else {
            // If there's no space, assume it's a single word name
            this.name = ("" + name.charAt(0)).toUpperCase() + name.substring(1).toLowerCase();
        }

        boolean isValid = false;
        if (urn.length() == 5){
            isValid = true;
        }
        if (isValid){
            this.urn = urn;
        } else {
            this.urn = "0000";
        }

        this.moduleList = new ArrayList<>();
        this.name = name;
    }

    public String getUrn() {
        return urn;
    }

    // Getter for name
    public String getName() {
        return name;
    }

    public void addModuleList(Module m){
        for (int i = 0; i < moduleList.size(); i++) {
            if (moduleList.get(i).getName() == m.getName()) {
                System.out.println("This module already exists");  // If the module already exists, exit the method
                return;
            }
        }
        moduleList.add(m);  
    }

    public String printModules() {
        StringBuilder modules = new StringBuilder();
        for (int i = 0; i < moduleList.size(); i++) {
            modules.append(moduleList.get(i).getName());  // Append module code
            if (i < moduleList.size() - 1) {
                modules.append(", ");  // Add comma if it's not the last module
            }
        }
        return modules.toString();  // Return the concatenated module codes
    }


}
