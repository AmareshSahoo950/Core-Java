package Challenges;

import java.util.Scanner;

public class Utility {

    public static  int userNumInput(){
        Scanner input = new Scanner(System.in);
        return input.nextInt();
    }

    public static  String userStringInput(){
        Scanner input = new Scanner(System.in);
        return input.nextLine();
    }

    public static int[] userArrayInput(){
        System.out.print("Enter the Array size : ");
        int size = userNumInput();
        int[] arr = new int[size];
        System.out.print("Enter values in an array : ");
        for (int i = 0; i < size; i++) {
            arr[i] = userNumInput();
        }
        return arr;
    }
}
//Challenges.Utility.userInput();