import java.util.Scanner;

public class Starpattern2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("How many column do you want print star:- ");
        int num = sc.nextInt();
        for (int i = 1; i<=num; i++){
            for (int j=num; j>=i; j--){
                System.out.print(" * ");
            }
            System.out.println();
        }
    }
}
