package Challenges;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

class Frequency {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1,3,5,3,7,4,2,1,4,6);
        System.out.println(Collections.frequency(list, 1));
        System.out.println(Collections.frequency(list, 2));
        System.out.println(Collections.frequency(list, 3));
        System.out.println(Collections.frequency(list, 4));
        System.out.println(Collections.frequency(list, 5));
        System.out.println(Collections.frequency(list, 6));
        System.out.println(Collections.frequency(list, 7));
        System.out.println(Collections.frequency(list, 8));
        System.out.println(Collections.frequency(list, 9));
    }
}
