import java.util.Scanner;

public class OctalToDecimalConvert {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter an Octal number:- ");
        String num = sc.nextLine();
        int decimal = Integer.parseInt(num,8);
        System.out.println("Decimal representation:- "+ decimal);
    }
}
