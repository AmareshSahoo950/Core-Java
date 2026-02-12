package Challenges;

import java.util.ArrayList;
import java.util.List;

public class ElementSwapInArrayList {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(3);
        list.add(2);
        list.add(5);
        list.add(7);
        list.add(5);
        list.add(4);
        System.out.println(list);
        elementSwapper(3,6, list);
    }

    static <T> void elementSwapper(int firstIndex, int secondIndex, List<T> list){
            T temp = list.get(firstIndex);

            list.set(firstIndex, list.get(secondIndex));
            list.set(secondIndex, temp);

        System.out.println(list);
    }

}
