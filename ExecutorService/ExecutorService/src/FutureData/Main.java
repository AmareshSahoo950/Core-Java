package FutureData;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Main {
    public static void main(String[] args) throws ExecutionException, InterruptedException {

        NameFetcher amaresh = new NameFetcher("Amaresh");
        NameFetcher aman = new NameFetcher("Aman");
        NameFetcher abhinash = new NameFetcher("Abhinash");


        ExecutorService service = Executors.newFixedThreadPool(1);

        Future<String> s1 = service.submit(amaresh);
        Future<String> s2 = service.submit(aman);
        Future<String> s3 = service.submit(abhinash);

        System.out.printf("\nThe name is : %s\n",s1.get());
        System.out.printf("\nThe name is : %s\n",s2.get());
        System.out.printf("\nThe name is : %s\n",s3.get());

        service.shutdown();

    }
}
