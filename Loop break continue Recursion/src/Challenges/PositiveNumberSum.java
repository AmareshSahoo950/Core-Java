package Challenges;

public class PositiveNumberSum {
    public static void main(String[] args) {
        int[] arr = Utility.userArrayInput();
        int sum = 0;

        for (int num : arr) {
            if (num < 0) continue;
            sum += num;
        }

        System.out.println("The Total Positive sum is : "+sum);
    }
}
