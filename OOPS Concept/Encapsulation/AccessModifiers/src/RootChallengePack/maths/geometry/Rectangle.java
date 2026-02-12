package RootChallengePack.maths.geometry;

public class Rectangle {

    private double length, breadth;

    public double getLength() {
        return length;
    }

    public Rectangle(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    void setLength(double length) {
        this.length = length;
    }

    public double getBreadth() {
        return breadth;
    }

    void setBreadth(double breadth) {
        this.breadth = breadth;
    }
}
