import java.util.HashSet;

public class FindCommonElement1 {
    public static void main(String[] args) {
        int[] arr1 = {1,2,3,4,5,6,6};
        int[] arr2 = {2,5,6,77,50,6};
        HashSet<Integer> hs = new HashSet<>();
        for (int i =0; i<arr1.length; i++){
            for (int j =0; j<arr2.length; j++){
                if (arr1[i] == arr2[j]){
                    hs.add(arr1[i]);
                }
            }

        }
        for (int commele : hs){
            System.out.print(commele);
        }

    }
}
