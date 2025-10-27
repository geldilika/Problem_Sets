package ProblemSet_9c;

public class Service {
    private String code;
    private String name;
    private VATRate rate;

    public Service(String code, String name, VATRate rate){
        if ( name.isEmpty() || code.isEmpty()){
            throw new IllegalArgumentException("Code and name cannot be null or empty.");
        }
        if (code.length() != 9) {
            throw new IllegalArgumentException("Invalid code length. The code must be exactly 9 characters.");
        }
        for (int i = 0; i < 4; i++) {
            if (!Character.isLetter(code.charAt(i))) {
                throw new IllegalArgumentException("Invalid code format. The first 4 characters must be letters.");
            }
        }

        for (int i = 4; i < 9; i++) {
            if (!Character.isDigit(code.charAt(i))) {
                throw new IllegalArgumentException("Invalid code format. The last 5 characters must be digits.");
            }
        }

        this.code = code;
        this.name = name;
        this.rate = rate;
    }
    public String getCode() {
        return code;
    }

    // Getter for name
    public String getName() {
        return name;
    }

    // Getter for VAT rate
    public VATRate getVatRate() {
        return rate;
    }
}
