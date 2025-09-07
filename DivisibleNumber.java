import java.util.Scanner;

public class DivisibleNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the upper limit: ");
        int limit = sc.nextInt();

        System.out.println("Numbers divisible by 2: ");
        for (int i = 1; i<= limit; i++){
            if (i % 2 == 0){
                System.out.print(i + " , ");
            }
        }
        System.out.println();

        System.out.println("Number divisible by 5: ");
        for (int i =1; i<= limit; i++){
            if (i % 5 ==0){
                System.out.print(i + " , ");
            }
        }
        System.out.println();

        System.out.println("Numbers divisible by 2 and 5: ");
        for (int i = 1; i<= limit; i++){
            if ((i % 2 ==0) && (i % 5 == 0)){
                System.out.print(i + " , ");
            }
        }
        sc.close();
    }
}
