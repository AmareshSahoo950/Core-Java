import java.util.Arrays;

public class TypesOfPrintingInJava {

    public static void main(String[] args) {
        //As we know how how string concatenation occupies memory so instead of using + we will use new statements.
       String name ="Amaresh";
       int marks = 100;
        System.out.printf("Hello %s your score is: %d%n%n", name, marks);
        System.out.println("With space alignment\n");
        System.out.println("With left spacing alignment");
        System.out.printf("Hello %10s your score is: %d %n%n", name, marks);
        System.out.println("With right spacing alignment");
        System.out.printf("Hello %-10s your score is: %d %n%n", name, marks);
        System.out.println("With right spacing alignment with Capitalization.");
        System.out.printf("Hello %-10S your score is: %d%n%n", name, marks);

        char star = '*';
//        System.out.printf("%5star");
//        System.out.printf("%5star");
//        System.out.printf("%5star");
//        System.out.printf("%5star");
//        System.out.printf("%5star");
//        System.out.printf("%5star");


        int num = 10000000;
        System.out.println("Using different flags with integers or numbers.");
        System.out.printf("using , with num  %,d  %n%n", num);

        System.out.println("Using + , flags");
        System.out.printf("%+,12d should be printed. %n%n", num);

        System.out.println("Using - + ,  flags");
        System.out.printf("%+,-12d should be printed.  %n%n", num);

        System.out.println("Using 0 - + ,  flags");
        System.out.printf("%0,12d should be printed.  %n%n", num);
        //Order of using flags is not fixed.

    }
}
