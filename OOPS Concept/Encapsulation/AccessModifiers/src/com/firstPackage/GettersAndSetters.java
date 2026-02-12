package com.firstPackage;

public class GettersAndSetters {

    private String name;
    private String color;
    private int noOfSeats;
    private int noOfWheels;
    private double fuelInLitres;

    //constructor is made default by me or else anybody can access my car's configuration.
    //But now I made it public to make it accessible by secondpackage classes as well.
   public GettersAndSetters(String name, String color, int noOfSeats, int noOfWheels, double fuelInLitres) {
        this.name = name;
        this.color = color;
        this.noOfSeats = noOfSeats;
        this.noOfWheels = noOfWheels;
        this.fuelInLitres = fuelInLitres;
    }

    public String getName() {
        return name;
    }


    public String getColor() {
        return color;
    }

    //default so that nobody else can change the name
     void setColor(String color) {
        this.color = color;
    }

    public int getNoOfSeats() {
        return noOfSeats;
    }


    public int getNoOfWheels() {
        return noOfWheels;
    }


    double getFuelInLitres() {
        return fuelInLitres;
    }

    void setFuelInLitres(double fuelInLitres) {
        this.fuelInLitres = fuelInLitres;
    }
}

