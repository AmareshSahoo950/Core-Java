package Challenges;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class CustomComparator {
    public static void main(String[] args) {
        List<String> animals = Arrays.asList("Tiger", "Lion", "Cheetah", "Zebra", "Giraffe", "Elephant","Lynx","Toad", "Cheetnad", "Liox");
        System.out.println(animals);
        sortInDescending(animals);
    }

    static void sortInDescending(List<String> stringList) {
//        Collections.sort(stringList);
//        Collections.reverse(stringList);

        //using Comparator
        Collections.sort(stringList, new Comparator<String>() {
            @Override
            public int compare(String o1, String o2) {
                if (o1.equals(o2))  return 0;
                else if (o1.charAt(0) < o2.charAt(0)) {
                    return 1;
                }
                else return -1;
            }
        });
        System.out.println(stringList);
        //comparator only checks first letter.
    }
}
