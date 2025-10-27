package ProblemSet_7a;

public class Module {
    private String name;

    public Module(String name){
        if (name.length() == 7 && name.startsWith("COM")){
            boolean isValid = true;
            for (int i = 3 ; i < name.length() ; i++){
                if (name.charAt(i) < '0' || name.charAt(i) > '9'){
                    isValid = false;
                    break;
                }
            }

            if (isValid){
                this.name = name;
            } else {
                this.name = "Error";
            }
        } else {
            this.name = "Error";
        }
    }

    public String getName(){
        return this.name;
    }
}
