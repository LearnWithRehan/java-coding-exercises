import java.util.ArrayDeque;
import java.util.Deque;

public class DeQueueExample {
    public static void main(String[] args) {
        Deque<String> deque = new ArrayDeque<>();
        deque.addFirst("Khan");
        deque.addLast("Rehan");
        System.out.println(deque);
    }
}
