package SynchronizeKeyword;

public class TestingSynchronize {

    public static void main(String[] args) {
        long startTime = System.currentTimeMillis();
        Counter counter = new Counter();

        SynchronizedClass s1 = new SynchronizedClass(counter);
        SynchronizedClass s2 = new SynchronizedClass(counter);

        s1.start();
        s2.start();

        try {
            s1.join();
            s2.join();
        } catch (InterruptedException e) {
            System.out.printf("Thread interrupted %s", e.getMessage());
        }

        long endTime = System.currentTimeMillis();
        System.out.printf("The Total count is : %d and total time taken is : %d", counter.getCount(), (endTime - startTime));
    }
}
