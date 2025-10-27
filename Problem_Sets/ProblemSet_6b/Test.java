package ProblemSet_6b;

public class Test {
    public static void main(String[] args) {
        palette palette = new palette();
        
        // Add some colours
        palette.addColour(P_COLOUR.RED);
        palette.addColour(P_COLOUR.YELLOW);
        palette.addColour(P_COLOUR.RED); // Duplicate should not be added
        palette.addColour(P_COLOUR.BLUE); // Adding a third colour
        
        // Output the colours in the palette
        System.out.println(palette.getColours());  // Should print "RED, YELLOW, BLUE"
        
        // Try adding more colours (should not be possible)
        palette.addColour(P_COLOUR.BLUE);
        palette palette1 = new palette();
        System.out.println(palette1.getColours());
    }
}
