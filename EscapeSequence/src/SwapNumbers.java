import java.util.Scanner;

public class SwapNumbers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter first number : ");
        int num_1 = input.nextInt();
        System.out.print("Enter second number : ");
        int num_2 = input.nextInt();

        num_1 = num_1 + num_2;
        num_2 = num_1 - num_2;
        num_1 = num_1 - num_2;

        System.out.println("The value of first number is "+num_1+ "\nThe value of second number is "+num_2);
    }
}
