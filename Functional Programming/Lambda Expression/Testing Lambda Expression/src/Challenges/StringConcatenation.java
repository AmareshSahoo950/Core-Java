package Challenges;

import java.util.List;

public class StringConcatenation {
    public static void main(String[] args) {
        List<String> animals = List.of("Tiger", "Lion", "cheetah", "Zebra", "Gorila", "Banamanush", "AdamkhorBagh");

        String concatenation = animals.stream()
                .filter(animal -> animal.length() < 10)
                .reduce("", (a, b) -> a + " " + b);

        System.out.println(concatenation);

    }
}
