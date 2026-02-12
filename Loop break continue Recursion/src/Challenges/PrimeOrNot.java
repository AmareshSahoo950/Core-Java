package Challenges;

public class PrimeOrNot {
    public static void main(String[] args) {
        System.out.print("Enter a number : ");
        int num = Utility.userNumInput();

        while (num <= 0) {
            System.out.println("Please Enter a valid number");
            num = Utility.userNumInput();
        }
        System.out.println(primeCheck(num) ? "It's a Prime number"  : "Not a Prime number." );
    }

    public static boolean primeCheck(int num) {
        for (int i = 2; i < num; i++) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }
}
