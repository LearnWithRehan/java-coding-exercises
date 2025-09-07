import java.util.HashMap;
import java.util.Map;

public class MapExample {
    public static void main(String[] args) {
        Map<Integer,String> map = new HashMap<>();
        map.put(1,"Java");
        map.put(2,"Kotlin");
        map.put(3,"C++");
        map.put(4,"C++");
        System.out.println(map);
    }
}
