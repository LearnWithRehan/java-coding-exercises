import java.util.HashSet;
import java.util.Set;

public class FindDuplicateElement2 {
    public static void main(String[] args) {
        int[] arr = {2,2,3,2,2,2,3,1,3,4,5};
        Set<Integer> s = new HashSet<>();
        for (int no: arr){
            boolean b = s.add(no);
            if (b == false){
                System.out.print(no+ " ");
            }
        }
    }
}
