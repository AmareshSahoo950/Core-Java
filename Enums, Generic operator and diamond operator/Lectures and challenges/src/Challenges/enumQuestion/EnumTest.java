package Challenges.enumQuestion;

public class EnumTest {
    public static void main(String[] args) {
        //Way 1
//        System.out.println(Day.MONDAY);
//        System.out.println(Day.TUESDAY);
//        System.out.println(Day.WEDNESDAY);
//        System.out.println(Day.THURSDAY);
//        System.out.println(Day.FRIDAY);

        //way 2 - correct way
        for (Day day : Day.values()) {
            System.out.printf("%s  %s\n", day, day.getValues());
        }

        /*
        Enum never stores more than 100 values
        It generally stores less number of constant values.
        */
    }
}