import java.util.LinkedList;
import java.util.Queue;

//Queue has LinkedList and priority Queue.
public class QueueInterface {
    public static void main(String[] args) {

        Queue<Integer> queue = new LinkedList<>();

        //Using add() and offer()
        queue.add(1);
        queue.offer(2);
        queue.offer(3);
        queue.offer(4);
        queue.offer(4);
        System.out.println(queue.add(7));
        System.out.println(queue.offer(7));

        Utility.printer(queue);

        //using remove() and poll()
        System.out.println(queue.remove());
        Utility.printer(queue);
        System.out.println(queue.poll());
        Utility.printer(queue);

        //using element() and peek()
        System.out.println(queue.peek());
        System.out.println(queue.peek());

    }
}
