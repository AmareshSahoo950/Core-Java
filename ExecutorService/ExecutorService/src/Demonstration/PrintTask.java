package Demonstration;

public class PrintTask implements Runnable {
    @Override
    public void run() {
        for (int i = 1; i <= 100; i++) {
            //using sleep to check await.Termination for 10 second time limit.

            try {
                Thread.sleep(40);
                System.out.printf("%d %c", i, symbol);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

        }
        System.out.printf("\n%s %c Task completed\n\n\n", Thread.currentThread().getName(), symbol);
    }

    private final char symbol;

    public PrintTask(char symbol) {
        this.symbol = symbol;
    }
}
