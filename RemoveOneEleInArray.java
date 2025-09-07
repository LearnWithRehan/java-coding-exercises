import java.util.Scanner;

public class RemoveOneEleInArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Do you want which element delete:- ");
        int[] a = {10,30,50,60,70,80};
        int delete = sc.nextInt();
        int count = 0;
        for (int i = 0; i<a.length; i++){
            if (delete == a[i]){
                for (int j = i; j<a.length-1; j++){
                    a[j] = a[j+1];
                }
                count +=1;
                break;
            }
        }
        if (count == 0){
            System.out.println("No available Data in this Array Pls Enter correct Element");
        }else {
            System.out.println("Array is:- ");
            for (int i =0; i<a.length; i++){
                System.out.print( + a[i]+" ");
            }
        }


    }
}
