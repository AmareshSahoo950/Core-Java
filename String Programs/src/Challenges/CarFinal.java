package Challenges;

public class CarFinal {

    final String carName;
    final String color;
    final int noOfSeats;
    final int noOfWheels;
    final int price;

    CarFinal(String carName, String color, int noOfSeats, int noOfWheels, int price) {
        this.carName = carName;
        this.color = color;
        this.noOfSeats = noOfSeats;
        this.noOfWheels = noOfWheels;
        this.price = price;
    }

    @Override
    public String toString() {
        return "CarFinal{" +
                "carName='" + carName + '\'' +
                ", color='" + color + '\'' +
                ", noOfSeats=" + noOfSeats +
                ", noOfWheels=" + noOfWheels +
                ", price=" + price +
                '}';
    }

    public static void main(String[] args) {
        CarFinal BMW = new CarFinal("BMW", "YELLOW", 5,4,20000000);
        System.out.println(BMW.toString());
    }
}
