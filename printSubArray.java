import java.util.Scanner;

public class printSubArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Array String:-");
        String s = sc.next();
        System.out.println("Enter the start index:-");
        int start = sc.nextInt();
        System.out.println("Enter the end index:-");
        int end = sc.nextInt();
        System.out.println(s.substring(start,end));
    }
}
