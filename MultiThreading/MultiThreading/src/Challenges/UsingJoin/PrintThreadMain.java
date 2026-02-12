package Challenges.UsingJoin;

public class PrintThreadMain {
    public static void main(String[] args) throws InterruptedException{

        PrintThread print1 = new PrintThread(1);
        PrintThread print2 = new PrintThread(2);
        PrintThread print3 = new PrintThread(3);

        Thread t1 = new Thread(print1);
        Thread t2 = new Thread(print2);
        Thread t3 = new Thread(print3);

        t1.start();
        System.out.printf("%s Started\n",t1.getName());
        t1.join();
        System.out.printf("%s Finished\n\n",t1.getName());

        t2.start();
        System.out.printf("%s Started\n",t2.getName());
        t2.join();
        System.out.printf("%s Finished\n\n",t2.getName());

        t3.start();
        System.out.printf("%s Started\n",t3.getName());
        t3.join();
        System.out.printf("%s Finished\n\n",t3.getName());

    }
}
