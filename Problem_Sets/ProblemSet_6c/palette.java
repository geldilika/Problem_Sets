package ProblemSet_6c;

public class palette {
    private P_COLOUR[] colours;

    public palette(){
        colours = new P_COLOUR[3];
    }

    public palette(P_COLOUR[] colours){
        colours = new P_COLOUR[3];
    }

    public void addColour(P_COLOUR colour) {
        // Check if the colour already exists in the array
    boolean isFull = true;
    for (int i = 0; i < colours.length; i++) {
        if (colours[i] == null) {
            isFull = false;  // If there's an empty spot, it's not full
            break;  // No need to check further
        }
    }

    // If the palette is full, print the "full" message
    if (isFull) {
        System.out.println("Palette is full. Cannot add more colours.");
        return;  // Exit the method if the palette is full
    }
        for (int i = 0; i < colours.length; i++) {
            if (colours[i] == colour) {  // Correct way to compare enum values
                System.out.println(colour + " is already in the palette.");
                return;  // Colour already exists, don't add again
            }
        }
    
        // Find the first empty spot (null value) in the array
        for (int i = 0; i < colours.length; i++) {
            if (colours[i] == null) {
                colours[i] = colour;  // Add the colour to the first empty spot
                return;
            }
        }
    
    }

    public String getColours(){
        StringBuilder colour = new StringBuilder();
        for (int i = 0; i < colours.length; i++) {
            if (colours[i] != null) {
                if (i < colour.length() - 1) {
                    colour.append(", ");
                }
                colour.append(colours[i]);
            }
            if (colour.length() == 0){
                return "No colours added";
            }
        }

        return colour.toString();
    }

    public String mixColours(){
        boolean hasRed = false;
        boolean hasBlue = false;
        boolean hasYellow = false;
        int count = 0;
        for (int i = 0; i < colours.length; i++) {
            if (colours[i] == P_COLOUR.RED){
                hasRed = true;
            }
            if (colours[i] == P_COLOUR.BLUE){
                hasBlue = true;
            } 
            if (colours[i] == P_COLOUR.YELLOW){
                hasYellow = true;
            }
            if (colours[i] != null){
                count++;
            } 
        }

        // Return result based on colour combinations
        if (count == 1) { // Only one colour
            return colours[0].name(); // Return the single colour
        }
        if (count == 3) { // All three primary colours
            return "BLACK";
        }
        if (hasRed && hasYellow){
            return "ORANGE";
        } 
        if (hasBlue && hasYellow){
            return "GREEN";
        } 
        if (hasRed && hasBlue){
            return "PURPLE";
        } 

        return "Invalid Combination"; // Fallback (shouldn't happen in valid cases)
    }

    public String display(){
        StringBuilder sb = new StringBuilder();
        boolean hasColours = false;
        // Get the colours in the palette
        for (int i = 0; i < colours.length; i++) {
            if (colours[i] != null) {
                hasColours = true;
                break;
            }
        }

        if (!hasColours) {
            sb.append("No colours to display");
        } else {
            String colours = getColours();  // Get the colours list
            sb.append(colours + " = " + mixColours());
        }

        return sb.toString();
    }
}
