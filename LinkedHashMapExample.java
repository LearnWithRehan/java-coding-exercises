import java.util.HashMap;
import java.util.Map;

public class LinkedHashMapExample {
    public static void main(String[] args) {
        Map<String,Integer> map = new HashMap<>();
        map.put("Java",1);
        map.put("Kotlin",2);
        map.put("Python",3);
        map.put("C",3);
        System.out.println(map);
    }
}
