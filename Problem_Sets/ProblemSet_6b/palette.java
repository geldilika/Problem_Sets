package ProblemSet_6b;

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
                if (colour.length() > 0) {
                    colour.append(", ");
                }
                colour.append(colours[i]);
            }
            if (colour.length() == 0){
                colour.append("No colours added");
            }
        }

        return colour.toString();
    }
}

