public class toStringImplementation {

    //Car example
    String name;
    int noOfWheels;
    int noOfSeats;
    String color;
    double maxSpeed;

    public toStringImplementation(String name, int noOfWheels, int noOfSeats, String color, double maxSpeed) {
        this.name = name;
        this.noOfWheels = noOfWheels;
        this.noOfSeats = noOfSeats;
        this.color = color;
        this.maxSpeed = maxSpeed;
    }

    @Override
    public String toString() {
        return "Welcome to the world of BMW";
    }

    public static void main(String[] args) {
        toStringImplementation swiftCar = new toStringImplementation("BMW M4", 4,5,"yellow", 360);

        System.out.println(swiftCar);
    }
}