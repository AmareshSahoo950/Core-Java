import java.util.Scanner;

public class MyArrayUtility {

    //1D Array
    public static int[] input() {
        Scanner inp = new Scanner(System.in);
        System.out.print("Enter the size of Array : ");
        int size = inp.nextInt();
        while (size <= 0) {
            System.out.print("Please Enter a valid array Size : ");
            size = inp.nextInt();
        }

        int[] arr = new int[size];
        System.out.println("Enter elements in an Array : ");
        for (int i = 0; i < size; i++) {
            System.out.print("Enter element no " + (i + 1) + " : ");
            arr[i] = inp.nextInt();
        }
        return arr;
    }

    //1D Array
    public static void displayArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    //2D Array
    public static int[][] input2dArray() {
        Scanner inp = new Scanner(System.in);
        System.out.print("Enter the size of outer Array : ");
        int row = inp.nextInt();
        System.out.print("Enter the size of Inner Array : ");
        int col = inp.nextInt();

        while (row <= 0 || col <= 0) {
            System.out.println("Please Enter valid array sizes : \n");
            System.out.print("Please Enter a valid array row Size : ");
            row = inp.nextInt();
            if (row > 0) {
                System.out.print("Please Enter a valid array column Size : ");
                col = inp.nextInt();
                if (col > 0) {

                }
            }
        }

        int[][] arr = new int[row][col];
        System.out.println("Enter elements in an Array : ");

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                System.out.print("Enter element in row " + i + " and col " + j + " : ");
                arr[i][j] = inp.nextInt();
            }
        }
        return arr;
    }

    //2D Array
    public static void display2dArray(int[][] arr) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }


}