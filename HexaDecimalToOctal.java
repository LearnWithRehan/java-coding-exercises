import java.util.Scanner;

public class HexaDecimalToOctal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter HexaDecimal Number:- ");
        String num = sc.nextLine();
        int decimal = Integer.parseInt(num,16);
        String octal = Integer.toOctalString(decimal);
        System.out.println("Octal representation:- "+ octal);
    }
}
