import java.util.Scanner;

public class ReverseNumb {
    public static void main(String[] args) {
        //from user
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number:- ");
        int num = sc.nextInt();
        System.out.print("Original Number:- "+ num);
        System.out.println();
        int rev = 0;
        while (num != 0){
            int digit = num % 10;
            rev = rev * 10 + digit;
            num = num / 10;
        }

        System.out.print("Reverse Number:- "+ rev);
    }
}
