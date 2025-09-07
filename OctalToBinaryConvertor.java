import java.util.Scanner;

public class OctalToBinaryConvertor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter an octal number:- ");
        String num = sc.nextLine();
        int decimal = Integer.parseInt(num,8);
        String binary = Integer.toBinaryString(decimal);
        System.out.println("Binary representation:- "+ binary);
    }
}
