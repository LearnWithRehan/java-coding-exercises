import java.util.Scanner;

public class BinaryToHexaDecimalNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Binary number:- ");
        String num = sc.nextLine();
        int decimal = Integer.parseInt(num,2);
        String hex = Integer.toHexString(decimal).toUpperCase();
        System.out.println("HexaDecimal No:- "+ hex);
    }
}
