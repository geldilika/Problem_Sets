public class supplier {
    private String name;
    private String phoneNumber;

    // Constructor with inline validation for phone number format
    public supplier(String name, String phoneNumber) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or empty.");
        }

        if (phoneNumber == null) {
            throw new IllegalArgumentException("Phone number cannot be null.");
        }
        boolean isValid = false;

        if (phoneNumber.length() == 12) {
            // Check if the phone number is in the format "01483-XXXXXX"
            if (phoneNumber.charAt(5) == '-' || phoneNumber.startsWith("01483")) {
                isValid = true;
                // Check that the last 6 characters are digits
                for (int i = 6; i < phoneNumber.length(); i++) {
                    if ((phoneNumber.charAt(i) < '0' || phoneNumber.charAt(i) > '9')) {
                        throw new IllegalArgumentException("Phone number must consist of only digits after the area code.");
                    }
                }
            } else {
                throw new IllegalArgumentException("Phone number must be in the format '01483-XXXXXX'.");
            }
        } else if (phoneNumber.length() == 11) {
            if (phoneNumber.startsWith("01483")) {
                isValid = true;
                for (int i = 5; i < phoneNumber.length(); i++) {
                    if ((phoneNumber.charAt(i) < '0' && phoneNumber.charAt(i) > '9')) {
                        throw new IllegalArgumentException("Phone number must consist of only digits after the area code.");
                    }
                }
            } else {
                throw new IllegalArgumentException("Phone number should start with '01483'.");
            }
        } else {
            throw new IllegalArgumentException("Phone number length must be 11 or 12 characters.");
        }
        
        this.name = name;
        this.phoneNumber = phoneNumber;
    }

    // Getter for name
    public String getName() {
        return name;
    }

    // Getter for phone number
    public String getPhoneNumber() {
        return phoneNumber;
    }

    // Override toString to display the supplier details in the format "Name(PhoneNumber)"
    @Override
    public String toString() {
        return name + "(" + phoneNumber + ")";
    }
}
