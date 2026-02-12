package Challenges;

import java.sql.SQLOutput;
import java.util.Scanner;

public class ExceptionHandling {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter two numbers : ");
        int first = input.nextInt();
        int second = input.nextInt();

        try{
            int num = first/second;
            System.out.println(num);
        }catch (ArithmeticException e){
            if (e.getMessage().equals("/ by zero")){
                System.out.println("Divide by zero occurred.");
            }else{
            throw e;
            }
        }
    }
}
