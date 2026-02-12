package com.firstPackage;

//Accessing in the same package.
// import com.firstPackage.Modifiers;

public class AccessTest {

    public static void main(String[] args) {
        //cannot access private variable.
       Modifiers m = new Modifiers("BMW", "Yellow", 5, 4);

    }
}
