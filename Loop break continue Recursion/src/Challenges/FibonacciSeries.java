package Challenges;

public class FibonacciSeries {
    public static void main(String[] args) {
        System.out.println("Fibonacci series using recursion");
        System.out.print("Enter the number of elements you want to print : ");
        int count = Utility.userNumInput();

        for (int i = 1; i <= count; i++) {
            System.out.print(fibonacci(i) + " ");
        }
    }

    public static int fibonacci(int position) {
       if(position == 1) return 0;
       if(position == 2) return 1;

       return fibonacci(position - 1) + fibonacci(position - 2);
    }
}
