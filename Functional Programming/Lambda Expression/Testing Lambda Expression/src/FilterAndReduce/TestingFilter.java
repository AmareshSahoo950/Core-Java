package FilterAndReduce;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class TestingFilter {
    public static void main(String[] args) {

        //Two ways of making a llist.
        //using Arrays.asList(....)
        //Using List.of(.....)
        List<String> fruits = Arrays.asList("Cherry", "pineapple", "Mango", "Banana", "Apple", "Orange", "date", "watermelon");
        List<String> animals = List.of("Tiger", "Lion", "Monkey", "Crocodile", "Zebra", "Giraffe", "Gorilla", "Hippopotamus");

        //Normal way of printing the list.
        System.out.println("\nNormal way of printing the list.");

        for (String fruit : fruits) {
            System.out.println(fruit);
        }


        //Using streams
        System.out.println("\nPrinting using Stream()");

        fruits.stream().forEach(new Consumer<String>() {
            @Override
            public void accept(String s) {
                System.out.println(s);
            }
        });


        //using Lambda expression with stream()
        System.out.println("\nLambda expression with stream()");

        fruits.stream().forEach(fruit -> System.out.println(fruit));


        //using Lambda Expression with stream() and filter()
        System.out.println(" Lambda Expression with stream() and filter()");
        fruits.stream()
                .filter(fruit -> fruit.endsWith("e")) // returns boolean
                .forEach(fruit -> System.out.println(fruit));
        //If we will not use forEach() or collect() then the stream() will not continue the data flow.
        //Stream(), filter() is not executed until a terminal operation like forEach() or collect() is invoked on the stream() .
        //Because filter() and map() perform Intermediate operation.
        //anything that passes a bunch/stream of values are considered as stream operations and
        // if it passes a single value then it is considered as a  terminal methods.

        System.out.println("\n Animal Stream containing e");
        animals.stream()
                .filter(animal -> animal.contains("e"))
                .forEach(animal -> System.out.println(animal));
    }
}
