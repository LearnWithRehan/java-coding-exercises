import java.util.Scanner;

public class BinaryToDecimalConvert {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a binary number:- ");
        String num = sc.nextLine();

        int decimal = Integer.parseInt(num,2);
        System.out.println("Decimal no is:- "+ decimal);
    }
}
