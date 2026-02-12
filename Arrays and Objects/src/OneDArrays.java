import java.util.Scanner;

public class OneDArrays {
    public static void main(String[] args) {
//        sumAndAverage();
//        numberOfOccurrences();
//        maximumAndMiniumElements();
//        isSortedArray();
//        deleteElement();
//        reverseArray();
//        palindrome();
//        mergeSortedArrays();
//        arraySorting();
    }

//--------------------------------------------------------------------------------

    public static void sumAndAverage() {
        System.out.println("Sum and Average Program - ");
        int arr[] = MyArrayUtility.input();
        double sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        System.out.println("The sum of the elements is " + sum);
        System.out.println("The Avg of the elements is " + (sum / arr.length));

    }

//--------------------------------------------------------------------------------

    public static void numberOfOccurrences() {
        System.out.println("Occurrence Program - ");
        int arr[] = MyArrayUtility.input(), count = 0;

        System.out.print("Enter the number to search : ");
        int target = new Scanner(System.in).nextInt();

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                count++;
            }
        }

        if (count == 0) {
            System.out.print("No Occurrences were found.");
        } else System.out.println(count + " occurrences were found");


    }

//--------------------------------------------------------------------------------

    public static void maximumAndMiniumElements() {
        int arr[] = MyArrayUtility.input(), min = arr[0], max = arr[0];

        if (arr.length == 0) {
            System.out.print(Integer.MIN_VALUE);
        }

        for (int i = 1; i < arr.length; i++) {
            if (min > arr[i]) {
                min = arr[i];
            }
            if (max < arr[i]) {
                max = arr[i];
            }
        }
        System.out.println("MAX :" + max + " MIN : " + min);
        System.out.println("Constant min value " + Integer.MIN_VALUE);
        System.out.println("constant max value " + Integer.MAX_VALUE);
    }

//--------------------------------------------------------------------------------

    public static void isSortedArray() {
        int arr[] = MyArrayUtility.input();
        boolean value1 = ascendingSort(arr);
        boolean value2 = descendingSort(arr);

        if (value1 == true || value2 == true) {
            System.out.println("It is Sorted");
        } else System.out.println("Not Sorted");
    }

    public static boolean ascendingSort(int arr[]) {
        //checking for increasing order sort
        for (int i = 1; i < arr.length; i++) {
            if (arr[i - 1] > arr[i]) {
                return false;
            }
        }
        return true;
    }

    public static boolean descendingSort(int arr[]) {
        //checking for increasing order sort
        for (int i = 1; i < arr.length; i++) {
            if (arr[i - 1] < arr[i]) {
                return false;
            }
        }
        return true;
    }

//--------------------------------------------------------------------------------

    public static void deleteElement() {
        System.out.println("Deletion Program - ");
        int arr[] = MyArrayUtility.input(), count = 0;

        System.out.print("Enter the number to delete : ");
        int target = new Scanner(System.in).nextInt();

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                count++;
            }
        }

        if (count == 0) {
            System.out.print(target + " is not available to delete.");
            return;
        }


        int resultArr[] = new int[arr.length - count];
        int newArrayIndex = 0;

        System.out.print("New array elements are : ");
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != target) {
                resultArr[newArrayIndex++] = arr[i];
                System.out.print(arr[i] + "  ");
            }
        }

        System.out.println("\nElements are deleted successfully.");

    }

//--------------------------------------------------------------------------------

    public static void reverseArray() {
        int arr[] = MyArrayUtility.input();

        for (int i = 0; i < arr.length / 2; i++) {
            int temp = arr[i];
            arr[i] = arr[(arr.length - 1) - i];
            arr[(arr.length - 1) - i] = temp;
        }

        System.out.print("The reversed Array is : ");
        MyArrayUtility.displayArray(arr);

    }

//--------------------------------------------------------------------------------

    public static void palindrome() {
        int arr[] = MyArrayUtility.input();

        if (arr.length <= 1) {
            System.out.println("Cannot find palindrome with " + arr.length + " element. ");
            return;
        }

        for (int i = 0; i < arr.length / 2; i++) {
            if (arr[i] != arr[(arr.length - i) - 1]) {
                System.out.print("Not a palindrome Array.");
                return;
            }
        }
        System.out.print("Palindrome array");
    }

//--------------------------------------------------------------------------------

    public static void mergeSortedArrays() {
        System.out.println("Merge Sorted Array Program-");
        int[] firstArray = MyArrayUtility.input();
        int[] secondArray = MyArrayUtility.input();
        int[] resultArray = merge(firstArray, secondArray);
        System.out.print("The merged Array is :\n");
        MyArrayUtility.displayArray(resultArray);
    }

    //Two pointer theorem
    public static int[] merge(int[] first, int[] second) {
        int[] resultArray = new int[first.length + second.length];
        int i = 0, j = 0, k = 0;
        while (i < first.length || j < second.length) {

            //If  i is big and j is small then we need (j == second.length) as (first[i] <= second[j])
            // j == second.length will be true and (first[i] <= second[j]) will be false
            // so resultArray[k++] = first[i++] will execute.

            //If  j is big and i is small then we need (i < first.length && first[i] <= second[j])
            //Here ( j == second.length ) will be false and ( i < first.length && first[i] <= second[j] ) will be false
            //so resultArray[k++] = second[j++];
            //For this second condition only we wrote (i < first.length &&)
            if (j == second.length || (i < first.length && first[i] <= second[j])) {
                resultArray[k++] = first[i++];
            } else {
                resultArray[k++] = second[j++];
            }
        }
        return resultArray;
    }
//--------------------------------------------------------------------------------


    public static void arraySorting() {

        int arr[] = MyArrayUtility.input();

        int i = 0;
        while (i < arr.length) {
            //for(int i = 0 ; i < arr.length; )
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] >= arr[j]) {
                    int swap = arr[i];
                    arr[i] = arr[j];
                    arr[j] = swap;
                    continue;
                }
            }
            i++;
        }

        System.out.print("Sorted Array  : ");
        MyArrayUtility.displayArray(arr);

    }


}
