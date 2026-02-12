package Challenges;

public class MaxValueInArray {
    public static void main(String[] args) {
        int arr[] = Utility.userArrayInput();
        int maxValue = Integer.MIN_VALUE;

        for(int  num : arr){
            if (num > maxValue) {
                maxValue = num;
            }
        }
        System.out.println("The maximum value is : "+ maxValue);
    }
}
