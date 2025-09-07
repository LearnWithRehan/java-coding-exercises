public class OneDimArray {
    public static void main(String[] args) {
        int[] a = {10,30,50};
//        for (int i =0; i< a.length; i++){
//            System.out.print(a[i] + " ");
//        }

        //second method

        for (int arr: a){
            System.out.print(arr+" ");
        }
    }
}
