public class Operator_Challenge_2 {

    public static void main(String[] args) {

        greatestAmongAll();
        leapYear();
        gradeSystem();
        ageGroup();
    }


    public static void greatestAmongAll() {
        int a = -14, b = -15, c = -12;

        if (a == b || a == c || b == c) {
            if (a == b) System.out.println("A and B are equal");
            else if (a == c) System.out.println("A and C are equal");
            else System.out.println("B and C are equal");
        } else {
            if (a > b && a > c) {
                System.out.println("A is greatest");
            } else if (b > c) {
                System.out.println("B is the greatest");
            } else System.out.println("C is the greatest");

        }
    }

    public static void leapYear() {
        int year = 2100;
        if (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)) {
            System.out.println("Leap Year");
        } else System.out.println("Not a leap year");
    }

    public static void gradeSystem() {
        double grade = 90.1;

        if (grade >= 90) System.out.println("A grade");
        else if (grade >= 75) System.out.println("B grade");
        else if (grade >= 60) System.out.println("C grade");
        else if (grade >= 30) System.out.println("D grade");
        else System.out.println("F grade");
    }

    public static void ageGroup() {
        int age = 23;

        if (age < 13) System.out.println("Child");
        else if (age < 20) System.out.println("Teen");
        else if (age < 60) System.out.println("Adult");
        else if (age >= 60) System.out.println("Senior");
    }
}
