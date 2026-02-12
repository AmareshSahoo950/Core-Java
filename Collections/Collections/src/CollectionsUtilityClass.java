import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CollectionsUtilityClass {

    public static void main(String[] args) {

        List<Integer> numList = new ArrayList<>();

        numList.add(2);
        numList.add(5);
        numList.add(8);
        numList.add(10);
        numList.add(-32);

        Utility.printer(numList);


        //addAll()
        Collections.addAll(numList, 12, 25, 37, 49);
        Utility.printer(numList);

        //sort()
        Collections.sort(numList);
        Utility.printer(numList);

        //binarysearch
//        System.out.println(Collections.binarySearch(numList, 0));


        //reverse()
        Collections.reverse(numList);
        Utility.printer(numList);

        //shuffle()
        Collections.shuffle(numList);
        Utility.printer(numList);

        //min and max
        System.out.println(Collections.max(numList));
        System.out.println(Collections.min(numList));


        //unmodifiable()
        List<Integer> unmodifiable = Collections.unmodifiableList(numList);
        //unmodifiable.add(11);
        Utility.printer(numList);

    }
}
