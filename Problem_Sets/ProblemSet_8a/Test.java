package ProblemSet_8a;

public class Test {
    public static void main(String[] args) {
        try {
            Customer customer = new Customer("Sophia", "Kazamia");
            System.out.println(customer.toString()); // Output: S. Kazamia
            

            // Invalid customer creation
            Customer invalidCustomer = new Customer("sophia", "Kazamia");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage()); // Output: Name must start with a capital letter and contain only lowercase alphabetic characters.
        }

        try {
            Customer invalidCustomer = new Customer("Sophia", "Kaz4mia");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage()); // Output: Surname must start with a capital letter and contain only lowercase alphabetic characters.
        }
    }
}
