package Challenges.CallableTask;

import java.util.concurrent.Callable;

public class Factorial implements Callable<Long> {

    public  long recurrsionfactorial(long num){
        if(num == 1 ) return 1;
        return num * recurrsionfactorial(num - 1);
    }

    @Override
    public Long call() throws Exception {
        return recurrsionfactorial(num);
    }

    private final long num;

    public Factorial(int num){
        this.num = num;
    }

}
