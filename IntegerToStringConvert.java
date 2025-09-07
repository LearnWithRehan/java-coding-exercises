import java.util.Scanner;

public class IntegerToStringConvert {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Integer value:- ");
        int num = sc.nextInt();
        String s = Integer.toString(num);
        if (s != null && s.equals(String.valueOf(num))){
            System.out.println("Rehan");
        }else {
            System.out.println("Wrong");
        }
    }
}
