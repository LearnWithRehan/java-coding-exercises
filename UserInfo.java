import java.util.Scanner;

public class UserInfo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Name:- ");
        String name = sc.next();
        System.out.println("Enter Father name:-");
        String father = sc.next();
        System.out.println("Enter Village:- ");
        String village = sc.next();
        System.out.println("Enter your age:- ");
        int age = sc.nextInt();
        System.out.println("Etner your gender:-  ");
        char gender = sc.next().charAt(0);
        System.out.println("Enter you mobile number:- ");
        long number = sc.nextLong();
        System.out.println(".....................................................................................");
        System.out.println("Name:-" + name);
        System.out.println("Father:-" + father);
        System.out.println("Village:-" + village);
        System.out.println("Age:- " + age);
        System.out.println("Gender:- " + gender);
        System.out.println("Mobile:- " + name);
    }
}
