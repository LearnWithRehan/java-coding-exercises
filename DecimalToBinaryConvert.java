import java.util.Scanner;

public class DecimalToBinaryConvert {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter decimal number:- ");
        int num = sc.nextInt();

        String binary = Integer.toBinaryString(num);

        System.out.println("Binar number is: "+ binary);
    }
}
