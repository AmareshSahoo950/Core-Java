package Challenges.BasicSingleThreadExecutor;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class PrintThreadMain {
    public static void main(String[] args) throws InterruptedException {

        PrintThread print = new PrintThread();

        try (ExecutorService service = Executors.newSingleThreadExecutor()) {

            service.submit(print);

            service.shutdown();

            if (!service.awaitTermination(5, TimeUnit.SECONDS)) {
                service.shutdownNow();
            }
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }

    }
}
