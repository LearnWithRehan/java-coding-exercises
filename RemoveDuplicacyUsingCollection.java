import java.util.HashSet;

public class RemoveDuplicacyUsingCollection {
    public static void main(String[] args) {
        int[] a = {1,2,5,7,1,3,70,20,7};
      HashSet<Integer> hs = new HashSet<>();

      for (int i=0; i<a.length; i++){
          hs.add(a[i]);
      }
        System.out.println("Remove Duplicate Element:- ");
      for (int ele: hs){

          System.out.print(ele+" ");
      }

    }

}
