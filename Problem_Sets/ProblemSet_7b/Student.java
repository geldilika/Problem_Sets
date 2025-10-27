package ProblemSet_7b;
import java.util.ArrayList;
import java.util.List;

public class Student {
	private String name;
	private String urn;
	private List<Module> moduleList;

	public Student(String name, String urn) {
		if (name == null) {
			this.name = "Error";
		}

		String[] firstandlast = name.split(" ");
		StringBuilder fullname = new StringBuilder();

		for (int i = 0; i < firstandlast.length; i++) {
			boolean isLower = true;
			for (int j = 1; j < firstandlast[i].length(); j++) {
				if(!Character.isLowerCase(firstandlast[i].charAt(j))) {
					isLower = false;
					break;
				}
			}
	
			if (Character.isUpperCase(firstandlast[i].charAt(0)) && isLower) {
				fullname.append(firstandlast[i]);
			} else {
				fullname.setLength(0);
				fullname.append("Error");
				break;
			}

			if (i < firstandlast.length - 1) {
				fullname.append(" ");
			}
		}

		boolean isValid = false;
		if (urn.length() == 5 && urn != null) {
			isValid = true;
		}
		if (isValid) {
			this.urn = urn;
		} else {
			this.urn = "0";
		}

		this.moduleList = new ArrayList<>();
		this.name = fullname.toString();
	}

	public String getUrn() {
		return urn;
	}

	public String getName() {
		return name;
	}

	public void addModuleList(Module m) {
		if (m == null) {
			System.out.println("Cannot add a null module");
		}

		for (int i = 0; i < moduleList.size(); i++) {
			if (moduleList.get(i).getName() == m.getName()) {
				System.out.println("This module already exists");
			}
		}
		moduleList.add(m);
	}

	public String printModules(){
		StringBuilder modules = new StringBuilder();
		for (int i = 0; i < moduleList.size(); i++) {
			modules.append(moduleList.get(i).getName());
			if (i < moduleList.size() - 1) {
				modules.append(", ");
			}
		}
		return modules.toString();
	}
}