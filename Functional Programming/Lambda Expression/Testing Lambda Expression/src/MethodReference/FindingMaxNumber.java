package MethodReference;

import java.util.Arrays;
import java.util.List;

public class FindingMaxNumber {
    public static void main(String[] args) {
        List<Integer> numList = Arrays.asList(2, 5, 10, 14, 7, 18, 19, 27, 15, 5, 7, 12, 4, 30);

        //Normal  way
        System.out.print("\nFinding the max number using reduce : ");
        int max = numList.stream()
                .reduce(Integer.MIN_VALUE, (a, b) -> (a > b) ? a : b);
        System.out.printf("%d", max);


        //using method reference
        System.out.print("\nMethod reference ");
        int max1 = numList.stream()
                .reduce(0, Integer::max);
        System.out.printf("%d", max1);

    }
}