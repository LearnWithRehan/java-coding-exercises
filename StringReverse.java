import java.util.Scanner;

public class StringReverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter string");
        String name = sc.next();
//        String reverse = "";
//        for (int i = name.length()-1; i>=0; i--){
//            reverse += name.charAt(i);
//        }
//        System.out.println("Original String:- "+ name);
//        System.out.println("Reverse String:- "+ reverse);

        //solution2

        String reverse = new StringBuilder(name).reverse().toString();
        System.out.println("Original String "+ name);
        System.out.println("Reverse String "+ reverse);
    }
}
