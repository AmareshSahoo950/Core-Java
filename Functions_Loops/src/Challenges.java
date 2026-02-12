import java.util.Scanner;

public class Challenges {
    public static void main(String[] args) {
//        multiplicationTable();
//        sumOfOddNumbers();
//        factorial();
//        sumOfDigits();
//        leastCommonMultiple();
//        greatestCommonDivisor();
//        primeNumber();
//        reverseDigits();
//        fibonacciSeries();
        armstrongNumber();
//        palindromeNumber();
    }

    public static int userInput() {
        Scanner sc = new Scanner(System.in);
        return sc.nextInt();
    }

    public static void multiplicationTable() {
        System.out.print("Enter a number to find multiplication : ");
        int number = userInput();
        for (int i = 1; i <= 10; i++) {
            System.out.println(number + " X " + i + " = " + (number * i));
        }
    }

    public static void sumOfOddNumbers() {
        System.out.print("Enter a number : ");
        int num = userInput(), sum = 0;
        for (int i = 1; i <= num; i++) {
            if ((i & 1) == 1) sum += i;
        }
        System.out.println("The sum of odd numbers is " + sum);
    }

    public static void factorial() {
        System.out.print("Enter a number : ");
        int num = userInput();
        long fact = 1;
        if (num < 2) System.out.println("1");
        else {
            for (int i = 2; i <= num; i++) {
                fact *= i;
            }
        }
        System.out.println("The factorial is : " + fact);
    }

    public static void sumOfDigits() {
        System.out.print("Enter a number : ");
        int num = userInput(), sum = 0;
        while (num > 0) {
            int digit = num % 10;
            sum += digit;
            num /= 10;
        }
        System.out.println("The sum of digits is " + sum);
    }

    public static void reverseDigits() {
        System.out.print("Enter a number : ");
        int num = userInput(), rev = 0;
        while (num > 0) {
            int digit = num % 10;
            rev = (rev * 10) + digit;
            num /= 10;
        }
        System.out.println("The reverse is " + rev);
    }


    public static void leastCommonMultiple() {
        System.out.println("Find LCM : ");
        System.out.print("Enter first number : ");
        int first = userInput();
        System.out.print("Enter second number : ");
        int second = userInput();

        if (first > 0 && second > 0) {
            if (first == 1) {
                System.out.print("The LCM is : " + second);
                return;
            }
            if (second == 1) {
                System.out.print("The LCM is : " + first);
                return;
            }

            for (int i = 1; i <= second; i++) {
                if ((first * i) % second == 0) {
                    System.out.println("The LCM is : " + (first * i));
                    return;
                }
            }

        } else System.out.print("Cannot find the LCM of the given numbers : " + first + ", " + second);
    }


    public static void greatestCommonDivisor() {
        System.out.println("Find GCD : ");
        System.out.print("Enter first number : ");
        int first = userInput();
        System.out.print("Enter second number : ");
        int second = userInput();
        int smallNum = 0, gcd = 1;
        if (first <= second) {
            smallNum = first;
        } else {
            smallNum = second;
        }

        for (int i = 2; i <= smallNum; i++) {
            if (first % i == 0 && second % i == 0) {
                gcd = i;
            }
        }
        System.out.println("GCD is : " + gcd);
    }

    public static void primeNumber() {
        System.out.print("Enter a number : ");
        int num = userInput(), count = 0;

        for (int i = 1; i <= num; i++) {
            if (num % i == 0) count++;
            if (count > 2) {
                System.out.println("Not a prime number");
                break;
            }
        }
        if (count == 2) System.out.println("It's a prime number " + num);
    }

    public static void fibonacciSeries() {
        System.out.print("Enter a number : ");
        int num = userInput();
        if (num < 0) {
            System.out.println("0");
            return;
        }
        if (num == 0) {
            System.out.println("1");
            return;
        }

        int a = 0, b = 1, c = 0;
        System.out.print("0 1 ");
        while (c <= num) {
            c = a + b;
            System.out.print(c + " ");
            a = b;
            b = c;
        }
        System.out.println();
    }

    public static void armstrongNumber() {
        System.out.print("Enter a number : ");
        int num = userInput(), sum = 0, temp = num, count = 0;
        if (num <= 0) {
            System.out.print("Not Armstrong");
            return;
        }
        while (num > 0) {
            count++;
            num /= 10;
        }
        num = temp;
        while (num > 0) {
            int digit = num % 10;
            sum += Math.pow(digit, count);
            num /= 10;
        }

        if (temp == sum)
            System.out.println("Armstrong number " + sum);
        else System.out.println("Not an Armstrong number.");
    }

    public static void palindromeNumber() {
        System.out.print("Enter a number : ");
        int num = userInput(), rev = 0, temp = num;
        while (num > 0) {
            int digit = num % 10;
            rev = (rev * 10) + digit;
            num /= 10;
        }

        if (temp == rev)
            System.out.println("Palindrome number " + temp);
        else System.out.println("Not an Palindrome number.");
    }

}
