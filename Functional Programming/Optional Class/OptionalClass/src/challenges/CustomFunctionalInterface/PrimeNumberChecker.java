package challenges.CustomFunctionalInterface;

import java.util.List;

public class PrimeNumberChecker {

    public static void main(String[] args) {

        List<Integer> numList = List.of(1, 2, 4, 6, 7, 5, 4, 3, 23, 67, 71, 61, 39);

        Mathematics isPrime = num -> {
            for (int i = 2; i <= num / 2; i++) {
                if (num % i == 0) return false;
            }
            return true;
        };

        //using lambda
        for (Integer num : numList) {
            System.out.printf("%d : %b\n",num, isPrime.check(num));
        }
//----------------------------------------------------------------------------------------------



    }
}

