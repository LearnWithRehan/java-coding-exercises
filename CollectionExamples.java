import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class CollectionExamples {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(2,5,1,64,45,6,2);
        Collections.sort(list);
        System.out.println(list);
    }
}
