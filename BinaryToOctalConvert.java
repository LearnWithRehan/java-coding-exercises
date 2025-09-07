import java.util.Scanner;

public class BinaryToOctalConvert {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a binary number:- ");
        String num = sc.nextLine();
        int decimal = Integer.parseInt(num,2);
        String ocatl = Integer.toOctalString(decimal);
        System.out.println("Ocatal:- "+ ocatl);
    }
}
