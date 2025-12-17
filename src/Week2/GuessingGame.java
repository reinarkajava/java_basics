package Week2;

import java.util.Scanner;

public class GuessingGame {

    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);

        // Exercise 41.1: Draw the number once before the loop
        int numberToGuess = drawNumber();
        
        // Exercise 41.3: Initialize a counter for guesses
        int guessesMade = 0;

        while (true) {
            System.out.print("Guess a number: ");
            int command = Integer.parseInt(reader.nextLine());
            guessesMade++; // Increment guesses each time a guess is made

            if (command == numberToGuess) {
                System.out.println("Congratulations, your guess is correct!");
                break; // Stop the loop
            } else if (command < numberToGuess) {
                System.out.println("The number is greater, guesses made: " + guessesMade);
            } else {
                System.out.println("The number is lesser, guesses made: " + guessesMade);
            }
        }
    }
    public static int drawNumber() {
        return new java.util.Random().nextInt(101);
    }
}