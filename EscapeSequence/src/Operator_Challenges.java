public class Operator_Challenges {

    public static void main(String[] args) {
        int a = 22, b = 10;
        arithematicOperators(a, b);
        floatingProducts();
        perimeterOfRectangle();
        areaOfTriangle();
        simpleInterest();
        CompoundInterest();
        Thermometer();

    }

    public static void arithematicOperators(int a, int b) {
        System.out.println("Addition : " + (a + b));
        System.out.println("Subtraction : " + (a - b));
        System.out.println("Multiplication : " + (a * b));
        System.out.println("Division : " + (a / b));
        System.out.println("Modulous : " + (a % b));
    }

    public static void floatingProducts() {
        float a = 1.5f, b = 3.25f;
        System.out.println("Floating Products : " + a * b);
    }

    public static void perimeterOfRectangle() {
        int length = 10, breadth = 15;
        System.out.println("The perimeter of the rectangle is :" + (2 * (length + breadth)));
    }

    public static void areaOfTriangle() {
        int height = 20, base = 12;
        System.out.println("The Area of the Triangle is" + (0.5 * base * height));
    }

    public static void simpleInterest() {
        float P = 20000, R = 10, T = 1.5f;
        System.out.println("The Simple Interest is : " + ((P * R * T) / 100));
    }

    public static void CompoundInterest() {
        float P = 20000, R = 10, T = 2f;

        double interest = P * Math.pow((1 + R / 100), T);
        System.out.println("The Compound Interest is : " + interest);
    }

    public static void Thermometer() {
        float fahrenheit = 74f;
        System.out.println("The Temperature in celcius is : " + (fahrenheit - 32) * 5 / 9);
    }

}
