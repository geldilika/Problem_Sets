package ProblemSet_9a;

public class Test {
    public static void main(String[] args) {
    try {
        // Create a Service with a STANDARD VAT rate
        Service service = new Service("ROOM12345", "Room Service", VATRate.STANDARD);

        // Create a Charge for this service with an amount of 100
        Charge charge = new Charge(100, service);

        // Calculate VAT on the charge
        double vat = charge.calculateVAT();

        // Output the results
        System.out.println("Charge amount: £" + charge.getCharge());
        System.out.println("VAT at " + service.getVatRate() + " rate: £" + vat);

    } catch (IllegalArgumentException e) {
        // Handle invalid inputs (e.g., invalid code format, negative charge amount)
        System.out.println("Error: " + e.getMessage());
    } catch (Exception e) {
        // Catch any other unexpected exceptions
        System.out.println("An unexpected error occurred: " + e.getMessage());
    }
}

}

