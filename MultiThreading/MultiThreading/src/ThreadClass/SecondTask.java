package ThreadClass;

public class SecondTask extends Thread {
    @Override
    public void run() {
        //second task
        for (int i = 0; i < 1000; i++) {
            System.out.printf("%d$ ", i);
        }

        System.out.printf("\n %s $ task completed\n", Thread.currentThread().getName());

    }
}
