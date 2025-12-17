package Week3;

import java.util.ArrayList;
import java.util.Scanner;

public class RepeatingWord {

    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);
        ArrayList<String> words = new ArrayList<String>();

        while (true) {
            System.out.print("Type a word: ");
            String input = reader.nextLine();

            // Check if the word is already in our list
            if (words.contains(input)) {
                System.out.println("You typed the word " + input + " twice.");
                break;
            }

            // If it's a new word, add it to the list
            words.add(input);
        }
    }
}