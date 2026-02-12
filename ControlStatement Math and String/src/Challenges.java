import java.util.Scanner;

public class Challenges {
    public static void main(String[] args) {
//        minimumOfTwoNumbers();
//        evenOrOdd();
//        absoluteValueOfInteger();
//        scoreChecker();
//        monthOfTheYear();
        simpleCalculator();
    }

    public static int userNumInput(int number) {
        Scanner input = new Scanner(System.in);
        if (number == 1) System.out.print("Enter a number : ");
        else System.out.print("Enter number " + number + " : ");
        return input.nextInt();
    }

    public static char userCharInput(int number) {
        Scanner input = new Scanner(System.in);
        if (number == 0) System.out.print("Enter a character : ");
        else System.out.print("Enter character " + number + " value : ");
        return input.next().charAt(0);
    }


    public static void minimumOfTwoNumbers() {
        System.out.println("Minimum of Two number : ");
        int num1 = userNumInput(1);
        int num2 = userNumInput(2);

        System.out.println(((num1 > num2) ? num2 : num1) + " is the minimum number. ");
    }


    public static void evenOrOdd() {
        System.out.println("Even or Odd : ");
        int num = userNumInput(1);

        System.out.println(((num & 1) == 1) ? num + " is Odd" : num + " is Even");
    }


    public static void absoluteValueOfInteger() {
        System.out.println("Absolute Value : ");
        int num = userNumInput(1);
        System.out.println("Absolute value of "+num+" is "+((num < 0) ? -num : num ));

    }


    public static void scoreChecker() {
        System.out.println("Score Checker : ");
        int score = userNumInput(0);

        String result = (score > 80) ? "High" : (score > 50) ? "Moderate" :  "Low";
        System.out.println("Your score is " + result);
    }


    public static void monthOfTheYear() {
        System.out.println("Month of the year : ");
        int month = userNumInput(0);

        String monthName = switch (month) {
            case 1 -> "January";
            case 2 -> "February";
            case 3 -> "March";
            case 4 -> "April";
            case 5 -> "May";
            case 6 -> "June";
            case 7 -> "July";
            case 8 -> "August";
            case 9 -> "September";
            case 10 -> "October";
            case 11 -> "November";
            case 12 -> "December";
            default -> "Invalid Input";
        };

        System.out.println("Your month is " + monthName);
    }


    public static void simpleCalculator() {
        System.out.println("Calculator : ");
        int num1 = userNumInput(1);
        int num2 = userNumInput(2);
        char symbol = userCharInput(0);

        String result = "";
        result += switch (symbol) {
            case '+' -> num1 + num2;
            case '-' -> num1 - num2;
            case '/' -> num1 / num2;
            case '*' -> num1 * num2;
            case '%' -> num1 % num2;
            case '^' -> Math.pow(num1,num2);
            default -> "Invalid Symbol";
        };
        System.out.println("The result is : "+ result);
    }


}
