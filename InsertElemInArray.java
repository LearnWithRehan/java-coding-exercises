public class InsertElemInArray {
    public static void main(String[] args) {
        int[] a= {1,2,3,4,5,6};
        int pos = 5;
        int ele = 50;
        for (int i = a.length-1; i>pos-1; i--){
            a[i] = a[i-1];
        }
       a[pos-1] = ele;
        for (int i =0; i<a.length; i++){
            System.out.print(a[i]+" ");
        }
    }
}
