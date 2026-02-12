import java.util.Scanner;

public class Bitwise_Operators {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int first = input.nextInt();
        System.out.print("Enter another number : ");
        int second = input.nextInt();
        bitwise_AND(first, second);
        bitwise_OR(first, second);
        bitwise_XOR(first, second);
        bitwise_Compliment(first);
        left_shift(first, second);
        right_shift(first, second);
        right_Triple_Shift(first, second);
        bitwiseOddEven(first);
    }

    public static void bitwise_AND(int first, int second ){
        System.out.println("The & result is : "+(first & second));
    }

    public static void bitwise_OR(int first, int second ){
        System.out.println("The | result is : "+(first | second));
    }

    public static void bitwise_XOR(int first, int second ){
        // 12 = 1100 and 5 = 0101 so 8 + 1 = 9
        System.out.println("The ^ result is : "+(first ^ second));
    }

    public static void bitwise_Compliment(int first){
        // first = 12  = 1100  => ~ => 1100 + 1 = 1101 => 13 add - to it => -13
        System.out.println("The ~ result is : "+(~first));
    }

    public static void left_shift(int first, int second ){
        //first = 4 = 100 => second = 1 => 1000 = 8
        System.out.println("The << result is : "+(first << second));
    }

    public static void right_shift(int first, int second ){
        // first = 4 = 100 => second = 1 => 010 = 2
        System.out.println("The >> result is : "+(first >> second));
    }

    public static void right_Triple_Shift(int first, int second ){
        // still doubt
        System.out.println("The >>> result is : "+(first >>> second));
    }

    public static void bitwiseOddEven(int first){
        if((first & 1) == 1){
            System.out.println("ODD : "+first);
        }
        else{
            System.out.println("EVEN : "+ first);
        }
    }
}
