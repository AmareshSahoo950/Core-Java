package Challenges.MapQuestion;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class CountryCapitals {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a country name : ");
        String country = input.nextLine();
        capitalFetch(country);
    }

    static Map<String, String> worldData() {

        Map<String, String> world = new HashMap<>();

        world.put("USA", "Washington, D.C.");
        world.put("Canada", "Ottawa");
        world.put("UK", "London");
        world.put("Germany", "Berlin");
        world.put("France", "Paris");
        world.put("Japan", "Tokyo");
        world.put("China", "Beijing");
        world.put("India", "New Delhi");
        world.put("Brazil", "Brasília");
        world.put("Australia", "Canberra");
        world.put("Russia", "Moscow");
        world.put("Italy", "Rome");
        world.put("Spain", "Madrid");
        world.put("Mexico", "Mexico City");
        world.put("South Africa", "Pretoria");
        world.put("Argentina", "Buenos Aires");
        world.put("Nigeria", "Abuja");
        world.put("Egypt", "Cairo");
        world.put("Saudi Arabia", "Riyadh");
        world.put("South Korea", "Seoul");
        return world;
    }

    static void capitalFetch(String country) {

        Map<String, String> world = worldData();
        if (world.containsKey(country)) {
            System.out.printf("The capital of %s is %s", country, world.get(country));
        }else{
            System.out.println("No countries found.");
        }

    }
}
