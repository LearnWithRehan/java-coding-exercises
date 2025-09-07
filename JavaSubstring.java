import java.util.Scanner;

public class JavaSubstring {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Array String:-");
        String s = scanner.next();
        System.out.println("Enter the start index:");
        int start = scanner.nextInt();
        System.out.println("Enter the end index:");
        int end = scanner.nextInt();
        System.out.println(s.substring(start,end));
    }
}
