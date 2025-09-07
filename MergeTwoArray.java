public class MergeTwoArray {
    public static void main(String[] args) {
        int[] arr1 = {20,40,50};
        int[] arr2 = {60,30,50,63,45};
        int arr1_len = arr1.length;
        int arr2_len = arr2.length;
        int tem_len = arr1_len + arr2_len;
        int[] temp_arr = new int[tem_len];

        for (int i =0; i<arr1.length; i++){
            temp_arr[i]= arr1[i];
        }

        for (int j =0; j<arr2.length; j++){
            temp_arr[arr1_len+j] = arr2[j];
        }
        System.out.println("Merge to Array is here:- ");
        for (int k = 0; k<tem_len; k++){
            System.out.print(temp_arr[k]+" ");
        }
    }
}
