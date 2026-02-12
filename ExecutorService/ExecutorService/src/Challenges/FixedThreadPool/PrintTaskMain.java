package Challenges.FixedThreadPool;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class PrintTaskMain {
    public static void main(String[] args) throws InterruptedException {

        try (ExecutorService service = Executors.newFixedThreadPool(4)) {

            for (int i = 1; i <= 10; i++) {
                PrintTask print = new PrintTask();
                service.submit(print);
            }


            service.shutdown();

            if (!service.awaitTermination(10, TimeUnit.SECONDS)) {
                System.out.println("Emergency ShutDown");
                service.shutdownNow();
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
