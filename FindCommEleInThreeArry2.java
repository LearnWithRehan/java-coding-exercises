import java.util.HashSet;

public class FindCommEleInThreeArry2 {
    public static void main(String[] args) {
        int[] arr1 = {2,4,6,8,8,9};
        int[] arr2 = {2,3,4,5,8,8,9,9};
        int[] arr3 = {2,4,5,7,8,8,8,8,8,9,9};
        int x=0,y=0,z=0;
        HashSet<Integer> hs = new HashSet<>();
        while (x<arr1.length && y<arr2.length && z<arr3.length){
          if (arr1[x] == arr2[y] && arr2[y] == arr3[z]){
              hs.add(arr1[x]);
              x++;
              y++;
              z++;
          } else if (arr1[x] < arr2[y]) {
              x++;

          } else if (arr2[y] < arr3[z]) {
              y++;

          }else {
              z++;
          }
        }
        for (int commele: hs){
            System.out.print(commele + " ");
        }
    }
}
