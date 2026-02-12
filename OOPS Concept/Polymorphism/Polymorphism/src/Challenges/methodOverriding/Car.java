package Challenges.methodOverriding;

public class Car extends Vehicle{

    void service(){
        super.service();
        System.out.println("Car service");
    }

    void app(){
        System.out.println("running");
    }
}
