package RunnableInterface;

public class JoinMethodMain {
    public static void main(String[] args) throws InterruptedException {
        long startTime = System.currentTimeMillis();


        PrintTaskThread p1 = new PrintTaskThread('*');
        PrintTaskThread p2 = new PrintTaskThread('$');
        PrintTaskThread p3 = new PrintTaskThread('#');

        Thread t1 = new Thread(p1);
        t1.setPriority(Thread.MIN_PRIORITY);
        t1.start();
        System.out.println("Thread 1 completed");

        Thread t2 = new Thread(p2);
        t2.setPriority(Thread.NORM_PRIORITY);
        t2.start();
        System.out.println("Thread 2 completed");


        //join() is called by thread 1 .
        // inside the main thread
        // before the calling of thread3.
        t1.join();

        //if Thread1 didn't finish its execution then Thread 3 will not start execution.


        Thread t3 = new Thread(p3);
        t3.setPriority(Thread.MAX_PRIORITY);
        t3.start();
        System.out.println("Thread 3 completed");

        long endTime = System.currentTimeMillis();
        System.out.printf("\n %s Total Time taken is %d\n", Thread.currentThread().getName(), (endTime - startTime));
    }
}

//there are two overloaded methods of join
//join(long milliseconds)
//join(long milliseconds, int nanoseconds)
