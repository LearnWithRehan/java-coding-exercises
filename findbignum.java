import java.util.Scanner;

public class findbignum {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Entere first number:- ");
        int num1 = sc.nextInt();
        System.out.println("Enter second number:- ");
        int num2 = sc.nextInt();
        System.out.println("Enter third number:- ");
        int num3 = sc.nextInt();
        if (num1 > num2 && num1 > num3){
            System.out.println(num1 + " first number is big");
        } else if (num2 > num1 && num2 > num3) {
            System.out.println(num2 + " second number is big");

        }else {
            System.out.println(num3 + " third number is big");
        }
    }
}
