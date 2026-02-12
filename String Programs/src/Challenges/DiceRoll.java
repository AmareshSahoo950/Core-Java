package Challenges;

import java.util.Scanner;

class DiceRoll {

    int roll() {
        double value = Math.random() * 6;
        return (int) Math.ceil(value);
    }


    public static void main(String[] args) {
        System.out.print("Roll the dice : ");

        DiceRoll dice = new DiceRoll();

        for (int i = 0; i < 100; i++) {
        System.out.print(dice.roll()+", ");

        }

    }
}


