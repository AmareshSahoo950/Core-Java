import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;

public class TestingOptional {
    public static void main(String[] args) {

        List<Integer> list = List.of();

        //Using normal way
        int sum = list.stream()
                .reduce(0, (a, b) -> a + b);

        System.out.println(sum);


        //Using Optional class
        System.out.println("\nusing Optional class ");
        Optional<Integer> sum1 = list.stream()
                .reduce((a, b) -> a + b);
        //No need to pass first argument in reduce method as we are using optional.

        if (sum1.isPresent()) System.out.println(sum1);
        else System.out.println("List is empty");
    }
}