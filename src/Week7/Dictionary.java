package Week7;

import java.util.HashMap;
import java.util.ArrayList;
import java.util.Scanner;

// Exercise 7.1 - 7.3: Dictionary Logic
class WordDictionary {
    private HashMap<String, String> translations;

    public WordDictionary() {
        this.translations = new HashMap<String, String>();
    }

    public void add(String word, String translation) {
        this.translations.put(word, translation);
    }

    public String translate(String word) {
        return this.translations.get(word);
    }

    public int amountOfWords() {
        return this.translations.size();
    }

    public ArrayList<String> translationList() {
        ArrayList<String> list = new ArrayList<String>();
        // Using keySet to iterate through the HashMap
        for (String key : this.translations.keySet()) {
            String entry = key + " = " + this.translations.get(key);
            list.add(entry);
        }
        return list;
    }
}

// Exercise 7.4 - 7.5: Text User Interface
class TextUserInterface {
    private Scanner reader;
    private WordDictionary dictionary;

    public TextUserInterface(Scanner reader, WordDictionary dictionary) {
        this.reader = reader;
        this.dictionary = dictionary;
    }

    public void start() {
        printInstructions();

        while (true) {
            System.out.print("\nStatement: ");
            String command = reader.nextLine().trim().toLowerCase();

            if (command.equals("quit")) {
                System.out.println("Cheers!");
                break;
            } else if (command.equals("add")) {
                add();
            } else if (command.equals("translate")) {
                translate();
            } else {
                System.out.println("Unknown statement");
            }
        }
    }

    private void add() {
        System.out.print("In Finnish: ");
        String word = reader.nextLine();
        System.out.print("Translation: ");
        String translation = reader.nextLine();
        this.dictionary.add(word, translation);
    }

    private void translate() {
        System.out.print("Give a word: ");
        String word = reader.nextLine();
        System.out.println("Translation: " + this.dictionary.translate(word));
    }

    private void printInstructions() {
        System.out.println("Statements:");
        System.out.println("  add - adds a word pair to the dictionary");
        System.out.println("  translate - asks a word and prints its translation");
        System.out.println("  quit - quits the text user interface");
    }
}

public class Dictionary {
    public static void main(String[] args) {

        WordDictionary dict = new WordDictionary();
        Scanner reader = new Scanner(System.in);

        TextUserInterface ui = new TextUserInterface(reader, dict);
        ui.start();
    }
}