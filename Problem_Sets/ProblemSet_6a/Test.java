public class Test {
    public static void main(String[] args) {
        try {
            // Create a Supplier object
            supplier supplier = new supplier("Stella", "01483-681234");
            System.out.println("Supplier: " + supplier); // Should print: Stella(01483-681234)

            // Create an Ingredient object (using the supplier created above)
            ingredient ingredient = new ingredient("Carrot", ingredientType.VEGETABLE, supplier, 100);
            System.out.println("Ingredient: " + ingredient); // Should print: Carrot (VEGETABLE, 100.0g) from Stella(01483-681234)

            // Calculate the cooked weight of the ingredient
            System.out.println("Cooked weight: " + ingredient.getCookedWeight() + "g"); // Should print: 80.0g

            // Invalid Supplier (Invalid phone number format)
            supplier invalidSupplier = new supplier("John", "01483-ABC123");
            System.out.println(invalidSupplier.toString());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());  // Will print the error message
        }
        

    }
}

