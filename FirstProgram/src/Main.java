import java.lang.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("Subscribe");
        rightHalfPyramid();
        System.out.println();
        reverseHalfPyramid();
        leftHalfPyramid();
    }

    public static void rightHalfPyramid() {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    public static void reverseHalfPyramid() {
        for (int i = 5; i > 0; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    public static void leftHalfPyramid() {
        for (int i = 5; i > 0; i--) {
            for (int j = 1; j <= i - 1; j++) {
                System.out.print(" ");
            }
            for (int k = 0; k < 6 - i; k++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}