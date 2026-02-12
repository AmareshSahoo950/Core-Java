package Challenges;

import java.util.Arrays;
import java.util.List;

public class PrintArrayOfString {
    public static void main(String[] args) {
        List<String> animals = Arrays.asList("Tiger", "Lion", "Gorilla", "Cheetah","Elephant", "Zebra");

        animals.stream().forEach(animal -> System.out.println(animal));
    }
}
