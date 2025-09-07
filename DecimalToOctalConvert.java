import java.util.Scanner;

public class DecimalToOctalConvert {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a decimal number:- ");
        int num = sc.nextInt();

        String octal = Integer.toOctalString(num);
        System.out.println("Octal :- "+ octal);
    }
}
