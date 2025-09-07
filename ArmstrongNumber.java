import java.util.Scanner;

public class ArmstrongNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number:- ");
        int number = sc.nextInt();
        int originalnumber = number;
        int result = 0;

        while (number != 0){
            int digit = number % 10;
            result += Math.pow(digit,3);
            number /= 10;
        }
        if (result == originalnumber){
            System.out.println(originalnumber + " is an Armstrong number");
        }else {
            System.out.println(originalnumber + " is not an Armstrong number");
        }
    }
}
