import java.util.Scanner;

public class Recursion {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter  a number : ");
        long  number = input.nextInt();
        long fact = factorial(number);
        System.out.println("Factorial is "+fact);
    }

    public static long factorial(long number){
        if(number == 1 ) return 1;

        return number * factorial(number - 1);

    }
}
