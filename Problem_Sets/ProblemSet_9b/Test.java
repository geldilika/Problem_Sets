package ProblemSet_9b;

public class Test {
    public static void main(String[] args) {
        // Create services with different VAT rates
        Service roomService = new Service("ROOM12345", "Room Service", VATRate.STANDARD);
        Service laundryService = new Service("LAUN12345", "Laundry", VATRate.LOW);

        // Create a new guest
        Guest guest = new Guest("Sid", "James", "12 North Lane, Guildford, Surrey", "01483 654321");

        // Add charges for the guest
        guest.addCharge(roomService, 60); // Room service at standard VAT
        guest.addCharge(laundryService, 90); // Laundry service at low VAT

        // Print the guest's details
        System.out.println(guest.toString());

        // Calculate and print total charges without VAT
        System.out.println("Total Charge without VAT: " + guest.calculateTotalChargeWithoutVAT());

        // Calculate and print VAT at each rate
        System.out.println("VAT at STANDARD rate: " + guest.calculateVATChargeAtRate(VATRate.STANDARD));
        System.out.println("VAT at LOW rate: " + guest.calculateVATChargeAtRate(VATRate.LOW));

        // Calculate and print total charge including VAT
        System.out.println("Total Charge including VAT: " + guest.calculateTotalChargeIncVat());
    }
}
