package Challenges.FixedThreadPool;

public class PrintTask implements Runnable {

    public int randomTimeInSeconds() {
        return (int) Math.floor(Math.random() * 5 + 1);
    }

    @Override
    public void run() {
        System.out.printf("%s \n", Thread.currentThread().getName());
        try {
            Thread.sleep(randomTimeInSeconds() * 1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
