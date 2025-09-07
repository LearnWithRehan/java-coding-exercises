import java.util.Scanner;

public class SumOfDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter an Integer:- ");
        int num = sc.nextInt();
        int sum = 0;
        int n = Math.abs(num);

        while (n>0){
            sum += n % 10;
            n /=10;
        }
        System.out.println("Sum of Digit:- "+ sum);
    }
}
