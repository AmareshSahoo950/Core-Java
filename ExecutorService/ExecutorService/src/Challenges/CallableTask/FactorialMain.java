package Challenges.CallableTask;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.*;

public class FactorialMain {
    public static void main(String[] args) throws InterruptedException, ExecutionException {

        try (ExecutorService service = Executors.newFixedThreadPool(2)) {

            //storing the future values in a list
            Map<Integer, Future<Long>> map = new HashMap<>();

            for (int i = 0; i < 10; i++) {
                int num = (int) Math.floor(Math.random() * 20 + 1);
                Factorial fact = new Factorial(num);
                map.put(num, service.submit(fact));
            }

            // Printing the future values with proper exception handling.
            //If we don't put the try and catch inside the lambda then the value.get() will throw exception which will be compile time.
            map.forEach((key, value) -> {
                try {
                    System.out.printf("\nFactorial of %d is %,d\n", key, value.get());
                } catch (ExecutionException | InterruptedException e) {
                    throw new RuntimeException(e);
                }
            });

            service.shutdown();

            if (!service.awaitTermination(10, TimeUnit.SECONDS)) {
                System.out.println("Emergency ShutDown");
                service.shutdownNow();
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        
    }
}
