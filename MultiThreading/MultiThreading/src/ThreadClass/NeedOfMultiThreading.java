package ThreadClass;

public class NeedOfMultiThreading {
    public static void main(String[] args) {
        long startTime = System.currentTimeMillis();
        //first task
        for (int i = 0; i < 1000; i++) {
            System.out.printf("%d* ", i);
        }

        System.out.println("\n * task completed");


        //second task
        for (int i = 0; i < 1000; i++) {
            System.out.printf("%d$ ", i);
        }

        System.out.println("\n $ task completed");


        //Third task
        for (int i = 0; i < 1000; i++) {
            System.out.printf("%d# ", i);
        }

        System.out.println("\n # task completed");

        long endTime = System.currentTimeMillis();
        System.out.printf("Total Time taken is %d", (endTime - startTime));
    }
}