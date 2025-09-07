import java.util.PriorityQueue;
import java.util.Queue;

public class QueueDemo {
    public static void main(String[] args) {
        Queue<String> queue = new PriorityQueue<>();
        queue.add("E");
        queue.add("B");
        queue.add("A");
        System.out.println(queue.poll());
    }
}
