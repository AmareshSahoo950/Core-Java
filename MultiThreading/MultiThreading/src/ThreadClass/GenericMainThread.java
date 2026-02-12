package ThreadClass;

public class GenericMainThread {
    public static void main(String[] args) {
        long startTime = System.currentTimeMillis();

        //defining multiple thread objects is considered as multiple threads.
        //Multiple threads can be defined in a single class(generic class).
        // Meaning a single class taking dynamic value so that we can create multiple objects of it.
        GenericTask dynamic1 = new GenericTask('*');
        dynamic1.start();

        GenericTask dynamic2 = new GenericTask('$');
        dynamic2.start();

        GenericTask dynamic3 = new GenericTask('#');
        dynamic3.start();

        long endTime = System.currentTimeMillis();
        System.out.printf("\n %s Total Time taken is %d\n", Thread.currentThread().getName(), (endTime - startTime));
    }
}
