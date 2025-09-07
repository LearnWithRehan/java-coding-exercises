import java.util.Scanner;

public class NumberConvertor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter an Integer:- ");
        int num = sc.nextInt();
        String binary = Integer.toBinaryString(num);
        System.out.println("Binary representation: "+ binary);

        System.out.println("Enter a Binary  number: ");
        String bin = sc.next();
        int decimal = Integer.parseInt(bin,2);
        System.out.println("Integer representation: "+ decimal);
        sc.close();
    }
}
