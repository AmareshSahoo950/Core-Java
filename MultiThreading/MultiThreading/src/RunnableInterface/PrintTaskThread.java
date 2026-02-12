package RunnableInterface;

/*
We implement Runnable interface because sometimes we have a child class which is going to become a Thread.
Meaning it is already extending a class it cannot extend another class called Thread.
Multiple inheritance is not allowed in java.
so we can extend our parent class and also implement the Runnable interface.
*/

public class PrintTaskThread implements Runnable {

    private final char symbol;

    public PrintTaskThread(char symbol) {
        this.symbol = symbol;
    }

    @Override
    public void run() {

        //Dynamic task
        for (int i = 1; i <= 1000; i++) {
            System.out.printf("%d%c  ", i, symbol);
        }

        System.out.printf("\n %s %c task completed\n", Thread.currentThread().getName(), symbol);
    }
}
