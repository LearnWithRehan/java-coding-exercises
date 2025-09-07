public class SelectionSort {
    public static void main(String[] args) {
        int[] a = {20,12,45,50,24};
        int min;
        int temp;
        for (int i =0; i<a.length; i++){
            min = i;
            for (int j = i+1; j< a.length; j++){
                if (a[j] < a[min]){
                   min = j;
                }
            }
            temp = a[i];
            a[i] = a[min];
            a[min] = temp;
        }
        for (int k =0; k<a.length; k++){
            System.out.print(a[k] + " ");
        }
    }
}
