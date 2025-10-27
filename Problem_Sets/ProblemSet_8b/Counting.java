package ProblemSet_8b;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Counting {

    // Default constructor
    public Counting() {
    }

    // Method to read the text file and count lines
    public String readTextFile(String file) throws FileNotFoundException, IOException {
        StringBuilder output = new StringBuilder();

        // Use the file parameter instead of hardcoding "words.txt"
        FileReader Freader = new FileReader(file);
        BufferedReader Breader = new BufferedReader(Freader);
        int counter = 1;

        String line = Breader.readLine();
        while (line != null) {
            // Append formatted output
            output.append(displayLine(line, counter) + "\n");
            line = Breader.readLine();
            counter++;
        }

        Breader.close();  // Close the reader to prevent memory leak
        return output.toString();
    }

    // Method to display each line with its corresponding number
    public String displayLine(String line, int counter) {
        return line + " : " + counter;
    }
}
