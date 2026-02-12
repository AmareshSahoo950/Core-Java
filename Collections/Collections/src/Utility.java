import java.util.Collection;

public class Utility {

    static <E> void printer(Collection<E> collection){
        for (E  e : collection) {
            System.out.print(e+" ");
        }
        System.out.println();
    }
}
