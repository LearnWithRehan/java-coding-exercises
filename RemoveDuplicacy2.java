import java.util.HashSet;

public class RemoveDuplicacy2 {
    public static void main(String[] args) {
        int[] a = {1,2,5,7,1,3,70,20,7};
        HashSet<Integer> hs = new HashSet<>();

        for (int i =0; i<a.length; i++){
            for (int j =i; j<a.length; j++){
                if (a[i] != a[j]){
                   hs.add(a[j]);
                }
            }
        }
        for (int no:hs){
            System.out.print(no+" ");
        }
    }
}
