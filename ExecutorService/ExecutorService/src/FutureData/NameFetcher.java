package FutureData;

import java.util.concurrent.Callable;

public class NameFetcher  implements Callable<String> {

    private final String name;

    public NameFetcher(String name) {
        this.name = name;
    }

    @Override
    public String call() throws Exception {
        System.out.printf("\nFetching the name of %s", name);
        Thread.sleep(2000);
        return name + " The Legend";
    }

}
