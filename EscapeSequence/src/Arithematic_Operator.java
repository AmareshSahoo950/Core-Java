public class Arithematic_Operator {
    public static void main(String[] args) {
        int  a = 10;
        int b = 4;
        String str= "";
        System.out.println(str.getClass().getSimpleName());

        System.out.println("Addition :"+ (a+b));
        System.out.println("Subtraction :"+ (a-b));
        System.out.println("Multiplication :"+ (a*b));
        System.out.println("Divison :"+ (a/b));
        System.out.println("Modulous :"+ (a%b));
        //There is no meaning in using modulous with floating values.
        //Modulous is only used with integers.
    }
}
