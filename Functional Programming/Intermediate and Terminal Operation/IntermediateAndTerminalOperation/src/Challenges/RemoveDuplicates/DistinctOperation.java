package Challenges.RemoveDuplicates;

import java.util.List;
import java.util.stream.Collectors;

public class DistinctOperation {
    public static void main(String[] args) {

        List<Integer> numList = List.of(1, 2,2, 3, 3, 4, 5, 6, 8, 9, 21, 7, 6);

        List<Integer> newList = numList.stream()
                .distinct()
                .collect((Collectors.toList()));

        System.out.println("numList " +numList);
        System.out.println("newList " +newList);
    }
}
