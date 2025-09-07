import java.util.Scanner;

public class RevNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner( System.in);
        System.out.println("Enter number:- ");
        int num = sc.nextInt();
        System.out.println("Original Number:- "+ num);
        int rem, rev=0;
        while (num != 0){
            rem = num % 10;
            rev = rev * 10 + rem;
            num = num / 10;
        }
        System.out.println("Reverse numbe:- " +rev);
    }
}
