public class MethodsOfObjectClassTest {
    public static void main(String[] args) {
        Person amar = new Person("Amar", 23);
        Person amar2 = new Person("Amar", 23);
        Person amar3 = amar2;


        if (amar3 == amar2) {
            System.out.println("match amar3 and amar2");
        } else {
            System.out.println("Not a match amar3 and amar2.");
        }

        if (amar3.equals(amar2)) {
            System.out.println("match amar3 and amar2");
        } else {
            System.out.println("Not a match amar3 and amar2.");
        }

        if (amar.equals(amar2)) {
            System.out.println("match amar and amar2");
        } else {
            System.out.println("Not a match amar and amar2.");
        }

        if (amar == amar2) {
            System.out.println("match amar and amar2");
        } else {
            System.out.println("Not a match amar and amar2.");
        }


        //Hashcode
        System.out.println(amar.hashCode() +" "+ amar2.hashCode() +" "+ amar3.hashCode());

    }
}