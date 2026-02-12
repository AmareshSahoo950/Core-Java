package challenges.Optional;

import java.util.Optional;

public class StringFetcher {
    public static void main(String[] args) {



//        Optional<String>  value = isOptional("Something");
        System.out.println(isOptional("Amar"));
        System.out.println(isOptional(""));
        System.out.println(isOptional("    "));
        System.out.println(isOptional(null));

    }

    static  Optional<String> isOptional(String str){
        if (str == null || str.isEmpty() || str.isBlank()) return Optional.empty();

        return Optional.of(str.toUpperCase());

    }
}
