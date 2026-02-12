package RunnableInterface;

public class ThreadPriority implements Runnable {

    private final char symbol;

    public ThreadPriority(char symbol) {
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
