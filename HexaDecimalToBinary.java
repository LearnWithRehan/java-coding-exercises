import java.util.Scanner;

public class HexaDecimalToBinary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a HexaDecimal number:- ");
        String num = sc.nextLine();
        int decimal = Integer.parseInt(num,16);
        String binary = Integer.toBinaryString(decimal);
        System.out.println("Binary representation:- "+ binary);
    }
}
