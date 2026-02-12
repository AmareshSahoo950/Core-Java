package Challenges.NestedClass;

public class TestArray {
    public static void main(String[] args) {
        ArrayOperations opr = new ArrayOperations(new int[]{1,3, 5,7,9, 11, 13, 15});

        ArrayOperations.Statistics st = opr.new Statistics();

        System.out.println(st.mean());
        System.out.println(st.median());
    }
}
