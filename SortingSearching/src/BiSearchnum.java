import java.util.Scanner;

public class BiSearchnum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number:-");
        int[] a = {2, 4, 6, 8,10,12,15};
        int item=sc.nextInt();
        int low=0;
        int high = a.length-1;
        int mid = (low+high)/2;

        while (low <= high){
            if (a[mid] == item){
                System.out.println("Item are persent " +mid+ " this position");
                break;
            } else if (a[mid] < item) {
                low = mid+1;

            }else {
                high = mid - 1;
            }
            mid = (low + high)/2;
        }
        if (low > high){
            System.out.println("Item not found in this list");
        }


    }
}
