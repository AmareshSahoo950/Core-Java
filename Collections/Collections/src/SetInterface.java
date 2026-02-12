import java.util.HashSet;
import java.util.Set;

public class SetInterface {
    public static void main(String[] args) {
        Set<String> names = new HashSet<>();

        System.out.println(names.add("Amaresh"));
        System.out.println(names.add("Sahoo"));

        //Adding same element again.
        System.out.println(names.add("Sahoo"));

        Utility.printer(names);

        //using contains()
        System.out.println(names.contains("Amaresh"));

        //using size()
        System.out.println(names.size());

        //using remove()
        System.out.println(names.remove("Sahoo"));
        System.out.println(names.size());

        //removing same element again
        System.out.println(names.remove("Sahoo"));
    }
}
