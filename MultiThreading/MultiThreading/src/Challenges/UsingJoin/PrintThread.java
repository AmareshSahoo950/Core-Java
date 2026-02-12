package Challenges.UsingJoin;

class PrintThread implements Runnable {

    private final int num;

    public PrintThread(int num) {
        this.num = num;
    }

    @Override
    public void run() {
        try {
            Thread.sleep(600);
            System.out.printf("%s Hello from Thread %d\n", Thread.currentThread().getName(), num);
            Thread.sleep(600);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
