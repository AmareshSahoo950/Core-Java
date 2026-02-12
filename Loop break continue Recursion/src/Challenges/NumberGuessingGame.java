package Challenges;

public class NumberGuessingGame {
    public static void main(String[] args) {
        int answer = 5, guess;
        do {
            System.out.print("Please enter a nnumber between 0 and 10 : ");
            guess = Utility.userNumInput();
        } while (!(guess == answer));
        System.out.println("You have successfully guessed the number.");
    }
}
