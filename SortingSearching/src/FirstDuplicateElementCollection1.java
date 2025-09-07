import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class FirstDuplicateElementCollection1 {
    public static void main(String[] args) {
        int[] a = {2,3,5,6,3,5};
       HashSet<Integer> hs = new HashSet<>();
        int temp =-1;
        for (int i = a.length-1; i>0; i--){
              if (hs.contains(a[i])){
                  temp = i;
              }else {
                  hs.add(a[i]);
              }
        }
        if (temp != -1 ){
            System.out.println("First Duplicate Element is:-"+a[temp]);
        }else {
            System.out.println("No first duplicate element");
        }
    }
}
