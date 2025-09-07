import java.util.HashSet;

public class FindCommEleInThreeArry1 {
    public static void main(String[] args) {
        int[] arr1 = {2,4,6,8,8};
        int[] arr2 = {2,3,4,5,8};
        int[] arr3 = {2,4,5,7,8,9};
        HashSet<Integer> hs = new HashSet<>();
        for (int i =0; i<arr1.length; i++){
            for (int j =0; j<arr2.length; j++){
                for (int k =0; k<arr3.length; k++){
                    if (arr1[i] == arr2[j] && arr2[j] == arr3[k] && arr1[i] == arr3[k]){
                       hs.add(arr1[i]);

                    }
                }
            }

        }
        for (int commel: hs){
            System.out.print(commel+ " ");
        }
    }
}
