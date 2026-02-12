package Challenges;

import java.util.function.BinaryOperator;

public class Multiplication {
    public static void main(String[] args) {

        //Creating a lambda function
        BinaryOperator<Integer> multiplication = (a, b) -> a * b;
        int result = multiplication.apply(2, 34);

        System.out.printf("Multiplication is : %d", result);
    }
}
