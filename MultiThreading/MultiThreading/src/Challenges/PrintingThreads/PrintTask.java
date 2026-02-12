package Challenges.PrintingThreads;

class PrintTask implements Runnable {

    private final int num;

    public PrintTask(int num) {
        this.num = num;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.printf("(%d) %s Hello from Thread %d\n",
                    i, Thread.currentThread().getName(), num);
        }
    }
}
