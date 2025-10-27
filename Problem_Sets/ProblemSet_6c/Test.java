package ProblemSet_6c;

public class Test {
    public static void main(String[] args) {
        palette palette = new palette();

        // Add colours to the palette
        palette.addColour(P_COLOUR.BLUE);
        palette.addColour(P_COLOUR.YELLOW);

        // Display the palette and the mixed colour
        System.out.println(palette.display()); // Output: "BLUE, YELLOW = GREEN"

        // Add a third colour and display again
        palette.addColour(P_COLOUR.RED);
        System.out.println(palette.display()); // Output: "BLUE, YELLOW, RED = BLACK"

        // Test a single colour
        palette singleColourPalette = new palette();
        singleColourPalette.addColour(P_COLOUR.RED);
        System.out.println(singleColourPalette.display()); // Output: "RED = RED"
    }
}
