import java.util.Scanner;

public class LinSearchingNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enere Integer number:- ");
        int[] arr ={2,4,6,7,8,96,46};
        int item = sc.nextInt();
        int temp=0;
        for (int i = 0; i<arr.length; i++){
            if (arr[i] == item){
                System.out.println("Item are persent " +i+" position");
                temp += 1;
            }
        }
        if (temp == 0){
            System.out.println("Item are not present in this list");
        }
    }
}
