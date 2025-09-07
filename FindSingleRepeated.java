public class FindSingleRepeated {
    public static void main(String[] args) {
        int[] a={2,3,2,5,3,5,9};
        int res = a[0];
        for (int i =1; i<a.length; i++){
            res = res ^ a[i];
        }
        System.out.println("Single repeated element is:- "+ res);
    }
}
