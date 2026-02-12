package FilterAndReduce;

import java.util.Arrays;
import java.util.List;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;

public class TestingReduce {
    public static void main(String[] args) {
        List<Integer> numList = Arrays.asList(2, 5, 10, 14, 7, 18, 19, 27, 15, 5, 7, 12, 4, 30);

        //Normal Way
        System.out.print("Normal way ");
        int sum = 0;
        for (Integer i : numList) {
            sum += i;
        }
        System.out.printf("%d ", sum);


        //Using stream()
        System.out.print("\nusing Streams ");
        int streamSum = numList.stream()
                .reduce(0, new BinaryOperator<Integer>() {
                    @Override
                    public Integer apply(Integer integer, Integer integer2) {
                        return integer + integer2;
                    }
                });

        System.out.printf("%d ", streamSum);

        //using lambdas
        System.out.print("\nusing Lambdas with Streams ");
        int lambdaStreamsum = numList.stream()
                .reduce(0, (a, b) -> a + b);
        System.out.printf("%d", lambdaStreamsum);


        //Finding the largest number in the list

        System.out.print("\nFinding the max number using reduce : ");
        int max = numList.stream()
                .reduce(Integer.MIN_VALUE, (a, b) -> (a > b) ? a : b);
        System.out.printf("%d", max);
    }
}
