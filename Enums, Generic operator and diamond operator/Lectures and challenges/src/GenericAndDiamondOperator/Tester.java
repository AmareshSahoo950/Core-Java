package GenericAndDiamondOperator;

public class Tester {
    public static void main(String[] args) {

        SpecificClass sp = new SpecificClass(20);

        System.out.println(sp.getValue());

        GenericClass<String> gc = new GenericClass<>("First value");
        System.out.println(gc.getValue());

        gc.setValue("Generic");
        System.out.println(gc.getValue());
    }
}
