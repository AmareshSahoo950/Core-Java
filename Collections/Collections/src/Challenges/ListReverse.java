package Challenges;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ListReverse {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8);
        reverse(list);
    }

    static void reverse(List<Integer> list) {
        //First way using Collections.reverse()
//        Collections.reverse(list);
//        System.out.println(list);

        //Second way by swapping the elements.
        for (int i = 0; i < list.size() / 2; i++) {
            int swap = list.get(i);
            list.set(i, list.get(list.size() - i -1));
            list.set(list.size() - i - 1, swap);
        }
        System.out.println(list);
    }
}
