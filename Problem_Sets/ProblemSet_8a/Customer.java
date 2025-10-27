package ProblemSet_8a;

public class Customer {
    private String name;
    private String surname;

    public Customer(String name, String surname){
        if (!validateInfo(name)) {
            throw new IllegalArgumentException("Name must start with a capital letter and contain only lowercase alphabetic characters.");
        }
        if (!validateInfo(surname)) {
            throw new IllegalArgumentException("Surname must start with a capital letter and contain only lowercase alphabetic characters.");
        }
        this.name = name;
        this.surname = surname;
    }

    public boolean validateInfo(String info){
        boolean isValid = true;
        if (info.isEmpty()){
            isValid = false;
        }
        if (!Character.isUpperCase(info.charAt(0))){
            isValid = false;
        }
        for (int i = 1; i < info.length(); i++) {
            if (!Character.isLowerCase(info.charAt(i))) {
                isValid = false; // Ensure all other characters are lowercase
            }
        }
        return isValid;
    }

    public char getName(){
        return name.charAt(0);
    }

    public String toString(){
        return getName() + ". " + surname;
    }
}
