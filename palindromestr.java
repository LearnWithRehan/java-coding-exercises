import java.util.Scanner;

public class palindromestr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter name:- ");
        String name = sc.next();
        String rev ="";
        for (int i = name.length()-1; i>=0; i--){
            rev = rev + name.charAt(i);
        }
        if (rev.equals(name)){
            System.out.println("This is palindrome string");
        }else {
            System.out.println("This is not palindrome string");
        }
    }
}
