import java.util.Scanner;

public class SumOfTwoNo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Input first number: ");
        int num1 = sc.nextInt();
        System.out.println("Input second number: ");
        int num2 = sc.nextInt();
        System.out.println("Input third number: ");
        int num3 = sc.nextInt();
        System.out.println("Result is: "+ sumoftwono(num1,num2,num3));
    }

    public static boolean sumoftwono(int p, int q, int r){
        return ((p + q) == r || (q + r) == p || ( p+r) == q);
    }
}
