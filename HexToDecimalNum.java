import java.util.Scanner;

public class HexToDecimalNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a HexaDecimal Number:- ");
        String num = sc.nextLine();
        int decimal = Integer.parseInt(num,16);
        System.out.println("Decimal representation:- "+ decimal);
    }
}
