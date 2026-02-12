import java.util.Scanner;

public class TwoDArrays {
    public static void main(String[] args) {
//        searchIn2DArray();
//        sumAndAverageIn2DArray();
        sumOfDiagonalElements();
    }


    public static void searchIn2DArray() {
        System.out.println("2D Array search : ");
        int arr[][] = MyArrayUtility.input2dArray();

        System.out.print("Enter a number to search : ");
        int target = new Scanner(System.in).nextInt();

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if (arr[i][j] == target) {
                    System.out.print("The number is found at row no " + i + " and column no " + j);
                    return;
                }
            }
        }
        System.out.print("No such numbers found.");

    }

//--------------------------------------------------------------------------------

    public static void sumAndAverageIn2DArray() {
        System.out.println("Sum and average in 2D array");
        int arr[][] = MyArrayUtility.input2dArray();
        double sum = 0;

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                sum += arr[i][j];
            }
        }
        System.out.println("The sum of the elements is " + sum + " average is " + sum / (arr.length * arr[0].length));
    }
//--------------------------------------------------------------------------------

    //To perform diagonal sum in a 2d array we must have same number of rows and columns.
    public static void sumOfDiagonalElements() {
        System.out.println("sum of diagonals : ");
        int[][] arr = MyArrayUtility.input2dArray();
        int row = arr.length, col = arr[0].length;

        if (row != col) {
            System.out.print("Need a homogeneous Matrix to perform diagonal sum.");
            return;
        }

        long sum = matrixSum(arr, row, col);

        if ((row & 1) == 1) {
            System.out.println("Sum of " + row + " X " + col + " matrix is : " + sum);
        } else {
            System.out.println("Sum of " + row + " X " + col + " matrix is : " + sum);
        }
    }

    public static long matrixSum(int[][] arr, int row, int col) {
        int sum = 0;

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                //for left diagonal  00 11 22 ...
                // we don't even need j loop for this because we can write sum+=arr[i][i];
                if (i == j) {
                    sum += arr[i][j];
                }
                //for right diagonal
                // sum = row or col /2 like 02 11 20 which all sums up to 2.
                else if (i + j == (row - 1)) {
                    sum += arr[i][j];
                }
            }
        }

//=================================================
//        we can also use while loop  for this case.
//        for left diagonal
//        int sumVariable = 0;
//        int i = 0;
//        while (i < row) {
//            sumVariable += arr[i][i];
//            i++;
//        }
//
//        //for right diagonal
//        int j = 0;
//        while (j < row) {
//            sumVariable += arr[j][row - 1 - j];
//            j++;
//        }

//=================================================

        return sum;


    }


}