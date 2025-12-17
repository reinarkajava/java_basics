package Week3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class WordSorter {

    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);
        ArrayList<String> words = new ArrayList<String>();

        while (true) {
            System.out.print("Type a word: ");
            String input = reader.nextLine();

            // Check if the input is an empty string
            if (input.isEmpty()) {
                break;
            }

            words.add(input);
        }

        // Sort the list alphabetically
        Collections.sort(words);

        System.out.println("You typed the following words:");
        for (String word : words) {
            System.out.println(word);
        }
    }
}