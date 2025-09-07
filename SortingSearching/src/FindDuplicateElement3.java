import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class FindDuplicateElement3 {
    public static void main(String[] args) {
        int[] arr = {2,2,3,2,2,2,3,1,3,4,5};
        Map<Integer,Integer> hm = new HashMap<>();
        for (int no : arr){
            Integer count = hm.get(no);
            if (count == null){
                hm.put(no,1);
            }else {
                count += 1;
                hm.put(no,count);
            }
        }
        System.out.println("Duplicate element are here...........");
        Set<Map.Entry<Integer,Integer>> es = hm.entrySet();
        for (Map.Entry<Integer,Integer> me:es){
            if (me.getValue()>1){
                System.out.print(me.getKey()+" ");
            }
        }

    }
}
