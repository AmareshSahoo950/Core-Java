package Challenges.ThreadState;

public class PrintThreadStateMain {
    public static void main(String[] args) throws InterruptedException{

        PrintThreadState print1 = new PrintThreadState(1);

        Thread t1 = new Thread(print1);

        System.out.println(t1.getState());
        Thread.sleep(3000);

        t1.start();
        System.out.println(t1.getState());
        Thread.sleep(3000);


        System.out.println(t1.getState());
        Thread.sleep(3000);

    }
}
