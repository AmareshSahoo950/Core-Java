package ThreadClass;

public class MainThread {
    public static void main(String[] args) {
        long startTime = System.currentTimeMillis();

        //defining multiple thread objects is considered as multiple threads.
        //Multiple threads can be defined in a generic class. Meaning a single class taking dynamic value so that we can create multiple objects of it.
        FirstTask t1 = new FirstTask();
        SecondTask t2 = new SecondTask();
        ThirdTask t3 = new ThirdTask();
        t1.start();
        t2.start();
        t3.start();

        long endTime = System.currentTimeMillis();
        System.out.printf("\nTotal Time taken is %d\n", (endTime - startTime));
    }
}
