package Challenges.ThreadState;

class PrintThreadState implements Runnable {

    private final int num;

    public PrintThreadState(int num) {
        this.num = num;
    }

    @Override
    public void run() {
            System.out.printf("%s Hello from Thread %d\n", Thread.currentThread().getName(), num);
    }
}
