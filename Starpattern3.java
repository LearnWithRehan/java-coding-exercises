import java.util.Scanner;

public class Starpattern3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("How many line print start:- ");
        int star = sc.nextInt();
        for (int i = 1; i<=star; i++){
            for (int j = 1; j<=i; j++){
                System.out.print(" * ");
            }
            System.out.println();
        }
        for (int i = 1; i<=star; i++){
            for (int j = star; j>=i; j--){
                System.out.print(" * ");
            }
            System.out.println();
        }
    }
}
