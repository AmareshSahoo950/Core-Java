public class Variable {
    public static void main(String[] args) {
        int number = 20;
        System.out.println(number);
        float decimalValue = 3.0f;
        System.out.println(decimalValue);
        double longDecimal = 32.98478294;
        System.out.println(longDecimal);
        boolean isVegetarian = true;
        System.out.println(isVegetarian);

        char letter = 'k';
        System.out.println(letter);
        String name = "ohiyogozaimasu";
        System.out.println(name);

        String s = "";
        for (int i = 0; i < 5; i++) {
            s += i;
            System.out.println(s);
        }
            StringBuilder str = new StringBuilder(s);
        System.out.println("Str reverse :"+ str);
        if(str.toString().equals(s)) System.out.println(true);
        System.out.println(str.getClass().getSimpleName());
    }
}