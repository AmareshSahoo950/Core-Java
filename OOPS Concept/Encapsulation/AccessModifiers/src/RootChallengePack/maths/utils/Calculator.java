package RootChallengePack.maths.utils;


//Instead of writing * like the below statement we wrote individual class names as it is the recommended practise
//import Challenges.lectures.geometry.*;

import RootChallengePack.maths.geometry.Circle;
import RootChallengePack.maths.geometry.Rectangle;

public class Calculator {

    public static void main(String[] args) {
        Circle circle = new Circle(3.5);
        Rectangle rect = new Rectangle(4.2, 5.7);


        double circlearea = Math.PI * Math.pow(circle.getRadius(), 2);
        double rectArea = 2* rect.getLength() * rect.getBreadth();

        System.out.printf("The Area of the Circle is : %f%n The Area of the rectangle is : %f  ", circlearea, rectArea);

    }
}
