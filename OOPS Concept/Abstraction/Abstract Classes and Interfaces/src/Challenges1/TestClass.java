package Challenges1;

public class TestClass {
    public static void main(String[] args) {
        Circle c = new Circle(4.5);
        Square s = new Square(11.5);

        System.out.printf("Circle : %.2f\n", c.calculateArea());
        System.out.printf("Square : %.2f", s.calculateArea());
    }
}
