import java.util.TreeSet;

public class TreeSetExample {
    public static void main(String[] args) {
        TreeSet<Integer> ts = new TreeSet<>();
        ts.add(100);
        ts.add(200);
        ts.add(1000);
        ts.add(300);
        ts.add(400);
        System.out.println(ts);
    }
}
