public class SearchSecondSmallestNum {
    public static void main(String[] args) {
        int[] a = {1,23,45,67,89,200,400,1000};
        int temp;
        for (int i =0; i<a.length; i++){
            for (int j = i+1; j< a.length; j++){
                if (a[i] > a[j]){
                    temp = a[i];
                    a[i] = a[j];
                    a[j] = temp;

                }
            }
        }
        for (int k =0; k<a.length; k++){
            System.out.print(a[k]+ " ");
        }
        System.out.println();
        System.out.println("The second smallest number is:- " + a[1]);
    }
}
