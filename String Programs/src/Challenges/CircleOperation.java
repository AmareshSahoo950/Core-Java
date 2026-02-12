package Challenges;

import java.util.Scanner;

class CircleOperation {

    double radiusInMm;

    CircleOperation(double radiusInMm) {
        this.radiusInMm = radiusInMm;
    }


    double getArea() {
        return Math.PI * Math.pow(radiusInMm, 2);
    }

    double getCircumference() {
        return 2 * Math.PI * radiusInMm;
    }

    //Way 2  instead of using  System.out.println use toString()

    @Override
    public String toString() {
        return "The Circumference of the circle is  : " + getCircumference()
                + "\nThe Area of the circle is  : " + getArea();
    }


    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.print("Enter the Radius in Mm : ");
        double radius = input.nextDouble();

        CircleOperation circle = new CircleOperation(radius);

        System.out.println("The Circumference of the circle is  : " + circle.getCircumference());
        System.out.println("The Area of the circle is  : " + circle.getArea());


        System.out.println(circle);
    }
}
