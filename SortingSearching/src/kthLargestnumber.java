import java.util.Scanner;

public class kthLargestnumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("How many index do you want largest number:- ");
        int[] a = {2,4,6,8,9,234,75,7,345};
        int kth = sc.nextInt();
        int temp;
        for (int i =0; i<a.length; i++){
            for (int j = i+1; j<a.length; j++){
                if (a[i] < a[j]){
                    temp = a[i];
                    a[i] = a[j];
                    a[j] = temp;
                }

            }
            if (i == kth-1){
                System.out.println(kth+ " Largest element is "+ a[i]);
                break;
            }

        }
        System.out.println(".............................................");
       for (int k =0; k<a.length; k++){
           System.out.print(a[k] + " ");
       }

    }
}
