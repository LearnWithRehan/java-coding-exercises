import java.util.Scanner;

public class Starpattern4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("How many lines print star do you want:-");
        int star = sc.nextInt();
        for (int i =1; i<=star; i++){
            for (int j = star; j>=i; j--){
                System.out.print(" ");
            }
            for (int k = 1; k<=i; k++){
                System.out.print("*");
            }
            System.out.println();
        }

    }
}
