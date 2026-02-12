package Challenges.ObjectClass;

public class OverrideTest {

    public static void main(String[] args) {
        Person amaresh = new Person("Amaresh", 22);
        Person abhinav = new Person("Abhinav", 23);
        Person ramesh = new Person("Ramesh", 24);

        Person duplicate = ramesh;

        System.out.println(amaresh.equals(abhinav));
        System.out.println(amaresh.equals(ramesh));
        System.out.println(ramesh.equals(duplicate));

        System.out.println(amaresh.hashCode());
        System.out.println(abhinav.hashCode());
        System.out.println(ramesh.hashCode());
        System.out.println(duplicate.hashCode());

    }
}
