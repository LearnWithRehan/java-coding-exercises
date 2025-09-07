import java.util.HashSet;

public class LongSubSecu{
    public static void main(String[] args) {
        int[] a = {1,3,5,80,40,7,9};
        HashSet<Integer> hs = new HashSet<>();
        for (int i =0; i<a.length; i++){
            hs.add(a[i]);
        }
        int long_leng=0;
        for (int i = 0; i<a.length; i++){
            if (!hs.contains(a[i]-1)){
                int no = a[i];
                while (hs.contains(no)){
                    no++;
                }
                if (long_leng<no-a[i]){
                    long_leng = no-a[i];
                }

            }
        }
        System.out.println("Longest sub seq lenth is :- "+long_leng);
    }
}
