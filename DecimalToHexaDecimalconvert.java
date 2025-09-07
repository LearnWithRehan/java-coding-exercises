import java.util.Scanner;

public class DecimalToHexaDecimalconvert {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a decimal number:- ");
        int num = sc.nextInt();

        String hex = Integer.toHexString(num).toUpperCase();
        System.out.println("Hexa Decimal number is :- "+ hex);
    }
}
