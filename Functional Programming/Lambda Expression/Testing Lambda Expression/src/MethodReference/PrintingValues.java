package MethodReference;

import java.util.List;

public class PrintingValues {
    public static void main(String[] args) {
        List<String> animals = List.of("Tiger", "Lion", "Monkey", "Crocodile", "Zebra", "Giraffe", "Gorilla", "Hippopotamus");

        //Printing in normal way
        animals.stream()
                .filter(animal -> animal.contains("e"))
                .forEach(animal -> System.out.println(animal));

        //printing using method reference
        System.out.println("printing using Method reference");
        animals.stream()
                .filter(animal -> animal.contains("e"))
                .forEach(System.out::println);
    }
}
