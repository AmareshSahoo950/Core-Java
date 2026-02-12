package Challenges.NestedClass;

import java.util.Arrays;

public class ArrayOperations {

    private int[] numbers;

    public ArrayOperations(int[] numbers) {
        this.numbers = numbers;
    }

    class Statistics {

        double mean() {
            double sum = 0;
            for (int number : numbers) {
                sum += number;
            }
            return sum/ numbers.length;
        }

        double median() {
                  Arrays.sort(numbers);
            return numbers[((numbers.length & 1) ==1) ? (numbers.length /2) : (numbers.length)/2 - 1];
        }

    }
}
