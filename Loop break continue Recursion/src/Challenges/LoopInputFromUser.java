package Challenges;

public class LoopInputFromUser {
    public static void main(String[] args) {
        System.out.print("Write a word : ");
        String word = Utility.userStringInput();

        while (true) {
            System.out.print("You wrote " + word + " Try something else ");
            word = Utility.userStringInput();
            if (word.equalsIgnoreCase("exit")) {
                break;
            }
        }
        System.out.println("You Exited successfully.");
    }

}
