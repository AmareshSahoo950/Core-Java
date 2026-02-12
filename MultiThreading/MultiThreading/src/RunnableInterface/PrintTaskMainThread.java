package RunnableInterface;

public class PrintTaskMainThread {
    public static void main(String[] args) {
        long startTime = System.currentTimeMillis();

/*
We implement Runnable interface because sometimes we have a child class which is going to become a Thread.
Meaning it is already extending a class it cannot extend another class called Thread.
Multiple inheritance is not allowed in java.
so we can extend our parent class and also implement the Runnable interface.
*/

        PrintTaskThread p1 = new PrintTaskThread('*');
        PrintTaskThread p2 = new PrintTaskThread('$');
        PrintTaskThread p3 = new PrintTaskThread('#');

        //we dont have a start() in Runnable interface so we have to create a Thread class.
        //new state
        Thread t1 = new Thread(p1);

        //runnable state
        t1.start();

        Thread t2 = new Thread(p2);
        t2.start();

        new Thread(p3).start();

        long endTime = System.currentTimeMillis();
        System.out.printf("\n %s Total Time taken is %d\n", Thread.currentThread().getName(), (endTime - startTime));
    }
}
