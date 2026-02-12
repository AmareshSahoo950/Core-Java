package Demonstration;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class MultiThreadExecutorMain {
    public static void main(String[] args) throws InterruptedException {
        ExecutorService service = Executors.newFixedThreadPool(4);

        for (int i = 35; i <= 45; i++) {
            PrintTask task = new PrintTask((char) i);
            service.submit(task);
        }

        service.shutdown();
        System.out.println("\n*******************1");

        //awaitTermination, here if task is completed within 10 seconds then it wil return true.
        //If 10 sec exceeded then it will return false.
        //Here we used not !
        // Meaning if the execution fails to complete within 10 seconds than it will return true.
        if(!service.awaitTermination(10, TimeUnit.SECONDS)){
            System.out.println("\n********************2");
            service.shutdownNow();
        }
    }
}

