package Enums;

class EnumTester {
    public static void main(String[] args) {
        //Using values of an enum
        TrafficSignal light = TrafficSignal.RED;
        light = TrafficSignal.YELLOW;
        light = TrafficSignal.GREEN;

        Grade score = Grade.A;
        Grade sc= Grade.B;
        System.out.println(score +" "+ sc);

        // valueOf()
        Grade grade = Grade.valueOf("A");
        System.out.println("Enums.Grade : "+grade);

        for(Grade g : Grade.values()){
            System.out.println(g);
        }
    }
}