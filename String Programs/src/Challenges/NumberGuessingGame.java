package Challenges;

import java.util.Scanner;

public class NumberGuessingGame {

    int random;

    NumberGuessingGame() {
        random = (int) Math.ceil(Math.random() * 100);
    }

    /**
     * @param guessNumber the number that player guessed
     * @return - Negative if the guessed Number is smaller.
     * - 0 if the guessed number is correct.
     * - Positive if the guessed Number is higher.
     */

    int guess(int guessNumber) {
        return guessNumber - random;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        NumberGuessingGame game = new NumberGuessingGame();

        System.out.println("Welcome to the guessing game. Guess the number between 1 and 100 ");
        int guess, result;

        do {
            System.out.print("Guess the number : ");
            guess = input.nextInt();
            result = game.guess(guess);

            if (result == 0) System.out.println("Congrats your guess is correct.");
            else if (result < 0) System.out.println("Please guess Higher");
            else System.out.println("Please Guess Lower.");
        } while (result != 0);
    }
}
