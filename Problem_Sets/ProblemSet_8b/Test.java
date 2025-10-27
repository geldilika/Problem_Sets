package ProblemSet_8b;

import java.io.FileNotFoundException;
import java.io.IOException;

public class Test {
    public static void main(String[] args) {
        Counting counting = new Counting();

        System.out.println(counting.readTextFile());
    }
}
