package com.firstPackage;

public class GetterAndSetterTest {
    public static void main(String[] args) {

        GettersAndSetters gs = new GettersAndSetters("BMW", "Cyan", 5, 4, 2.6);

        System.out.println(gs.getFuelInLitres());
        System.out.println(gs.getColor());
        gs.setColor("Black");
        System.out.println(gs.getColor());
        System.out.println(gs.getFuelInLitres());
    }
}
