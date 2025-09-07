import java.util.HashSet;

public class RemoveDuplicacy1 {
    public static void main(String[] args) {
        int[] a = {1,2,3,4,4,5,6,7,7};
        HashSet<Integer> hs = new HashSet<>();

        for (int i =0; i<a.length; i++){
            for (int j =i; j<a.length; j++){
                if (a[i] != a[j]){
                   hs.add(a[j]);
                }
            }
        }
        for (int remov:hs){
            System.out.print(remov+" ");
        }
    }
}
