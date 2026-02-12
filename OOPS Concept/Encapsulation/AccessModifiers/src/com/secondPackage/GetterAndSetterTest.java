package com.secondPackage;

import com.firstPackage.GettersAndSetters;

public class GetterAndSetterTest {
    public static void main(String[] args) {
        //cannot access GettersAndSetters constructor because it is default
        GettersAndSetters gs = new GettersAndSetters("BMW", "Cyan", 5, 4, 2.6);


        System.out.println(gs.getColor());

    }
}
