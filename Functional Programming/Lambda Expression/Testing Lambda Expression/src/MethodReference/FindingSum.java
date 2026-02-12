package MethodReference;

import java.util.Arrays;
import java.util.List;

public class FindingSum {
    public static void main(String[] args) {
        List<Integer> numList = Arrays.asList(2, 5, 10, 14, 7, 18, 19, 27, 15, 5, 7, 12, 4, 30);

        //Normal  way
        System.out.print("\nFinding the max number using reduce : ");
        int sum1 = numList.stream()
                .reduce(0, (a, b) -> a + b);
        System.out.printf("%d", sum1);


        //using method reference
        System.out.print("\nMethod reference ");
        int sum = numList.stream()
                .reduce(0, Integer::sum);

        System.out.printf("%d ", sum);
    }
}