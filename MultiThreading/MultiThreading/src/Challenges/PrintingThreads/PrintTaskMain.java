package Challenges.PrintingThreads;

public class PrintTaskMain {
    public static void main(String[] args) {
        PrintTask print1 = new PrintTask(1);
        PrintTask print2 = new PrintTask(2);
        
        Thread t1 = new Thread(print1);
        Thread t2 = new Thread(print2);

        t1.start();
        t2.start();




    }
}
