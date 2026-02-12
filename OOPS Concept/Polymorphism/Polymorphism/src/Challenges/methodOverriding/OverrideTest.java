package Challenges.methodOverriding;

public class OverrideTest {
    public static void main(String[] args) {

        Vehicle veh = new Vehicle();
        Vehicle v = new Car();
        Car c = new Car();

        veh.service();
        v.service();
        c.service();
    }
}
