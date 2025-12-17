package Week6;

import java.util.Scanner;

class GuessingGame {

    private Scanner reader;

    public GuessingGame() {
        this.reader = new Scanner(System.in);
    }

    // Exercise 105.1: Is greater than
    public boolean isGreaterThan(int value) {
        System.out.println("Is your number greater than " + value + "? (y/n)");
        String answer = reader.nextLine();
        return answer.equalsIgnoreCase("y");
    }

    // Exercise 105.2: Average
    public int average(int firstNumber, int secondNumber) {
        return (firstNumber + secondNumber) / 2;
    }

    // Exercise 105.3: Guessing logic
    public void play(int lowerLimit, int upperLimit) {
        instructions(lowerLimit, upperLimit);

        while (lowerLimit < upperLimit) {
            int middle = average(lowerLimit, upperLimit);

            if (isGreaterThan(middle)) {
                // If the number is greater than middle, the new lower limit is middle + 1
                lowerLimit = middle + 1;
            } else {
                // If not greater, the number must be middle or smaller
                upperLimit = middle;
            }
        }

        System.out.println("The number you're thinking of is " + lowerLimit + ".");
    }

    public void instructions(int lowerLimit, int upperLimit) {
        int maxQuestions = howManyTimesHalvable(upperLimit - lowerLimit);

        System.out.println("Think of a number between " + lowerLimit + "..." + upperLimit + ".");
        System.out.println("I promise you that I can guess the number you are thinking of with " + maxQuestions + " questions.");
        System.out.println("");
        System.out.println("Next I'll present you with a series of questions. Answer them honestly.");
        System.out.println("");
    }

    public static int howManyTimesHalvable(int number) {
        if (number <= 0) return 0;
        return (int) (Math.log(number) / Math.log(2)) + 1;
    }
}


public class Guessing {
    public static void main(String[] args) {
        GuessingGame game = new GuessingGame();

        // Start the game with range 1-100
        game.play(1, 100);
        
        // Example of a second round with a different range
        // game.play(10, 99);
    }
}