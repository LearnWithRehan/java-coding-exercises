import java.util.ArrayList;

public class FindEvenOddInArray {
    public static void main(String[] args) {
        int[] a = {2,4,5,6,7,24};
        ArrayList<Integer> arrayList1 = new ArrayList<>();
        ArrayList<Integer>  arrayList2 = new ArrayList<>();
        for (int i = 0; i<a.length; i++){
            if (a[i] % 2 ==0){
                arrayList1.add(a[i]);
            }else {
                arrayList2.add(a[i]);
            }
        }
        System.out.println("Even no is ");
        for (int no:arrayList1){
            System.out.print(no+" ");


        }
        System.out.println();
        System.out.println("Odd no is ");
        for (int no: arrayList2){
            System.out.print(no+" ");

        }
        System.out.println();
        System.out.println("Total Even no is:- "+ arrayList1.size());
        System.out.println("Total Odd no is:- "+ arrayList2.size());
    }
}
