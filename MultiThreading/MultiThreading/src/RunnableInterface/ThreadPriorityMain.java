package RunnableInterface;

public class ThreadPriorityMain {
    public static void main(String[] args) {
        long startTime = System.currentTimeMillis();


        PrintTaskThread p1 = new PrintTaskThread('*');
        PrintTaskThread p2 = new PrintTaskThread('$');
        PrintTaskThread p3 = new PrintTaskThread('#');

        Thread t1 = new Thread(p1);
        t1.setPriority(Thread.MIN_PRIORITY);
        t1.start();

        Thread t2 = new Thread(p2);
        t2.setPriority(Thread.NORM_PRIORITY);
        t2.start();

        Thread t3 = new Thread(p3);
        t3.setPriority(Thread.MAX_PRIORITY);
        t3.start();

        long endTime = System.currentTimeMillis();
        System.out.printf("\n %s Total Time taken is %d\n", Thread.currentThread().getName(), (endTime - startTime));
    }
}
