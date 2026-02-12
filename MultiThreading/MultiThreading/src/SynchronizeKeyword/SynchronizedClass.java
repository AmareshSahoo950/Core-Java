package SynchronizeKeyword;

public class SynchronizedClass extends Thread {

    private Counter counter;

    public SynchronizedClass(Counter counter) {
        this.counter = counter;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 1000; i++) {
            counter.increment();
        }
    }
}
