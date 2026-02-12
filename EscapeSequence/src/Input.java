import java.util.Scanner;

public class Input {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your name :");
        String name = input.nextLine();

        System.out.println("Welcome "+name+ " to KG Coding");

        System.out.print("Enter First numbers :");
        int a = input.nextInt();
        System.out.print("Enter Second numbers :");
        int b = input.nextInt();
        int sum = a+b;
        System.out.println("The sum of two numbers is : "+ sum);
    }
}
