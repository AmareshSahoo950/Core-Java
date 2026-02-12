public class FinalClassExample {

    final double PI = 3.1412;
    static final int STUDENT_ID = 23456;

    public static void main(String[] args) {
        someRandomMethod();
    }

    static void someRandomMethod() {
//      this.PI = 45;
        int id = STUDENT_ID;
    }
}
