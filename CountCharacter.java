import java.util.Scanner;

public class CountCharacter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter String:- ");
        String name = sc.nextLine();
        int length = name.length();
        System.out.println("Total lenth is:- "+ length);
    }
}
