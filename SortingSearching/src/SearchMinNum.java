public class SearchMinNum {
    public static void main(String[] args) {
        int[] a ={2,1,45,63,43,66,3,1000};
        int min = a[0];
        for (int i =1; i<a.length; i++){
            if (a[i] < min){
                min = a[i];
            }
        }
        System.out.println("Minimumb value is:- "+ min);
    }
}
