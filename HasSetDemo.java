import java.util.HashSet;
import java.util.Set;

public class HasSetDemo {
    public static void main(String[] args) {
        Set<Integer> set = new HashSet<>();
        set.add(100);
        set.add(200);
        set.add(300);
        set.add(300);
        set.add(500);
        System.out.println(set);
    }
}
