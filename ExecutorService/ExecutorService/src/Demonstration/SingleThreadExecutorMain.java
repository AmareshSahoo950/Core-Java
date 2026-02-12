package Demonstration;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class SingleThreadExecutorMain {
    public static void main(String[] args) {
        ExecutorService service = Executors.newSingleThreadExecutor();

        PrintTask star = new PrintTask('*');
        PrintTask dollar = new PrintTask('$');
        PrintTask hash = new PrintTask('#');

        service.submit(star);
        service.submit(dollar);
        service.submit(hash);

        service.shutdown();


    }
}
