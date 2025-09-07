import java.util.Scanner;

public class OctalToHexaDecimal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter an octal number:- ");
        String num = sc.nextLine();
        int decimal = Integer.parseInt(num,8);
        String hexadecimal = Integer.toHexString(decimal).toUpperCase();
        System.out.println("HexaDecimal representation:- "+ hexadecimal);
    }
}
