import java.util.Scanner;

public class SimpleIntrest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //si = (p * r * t)/100
      //  double p = 100, r=10,t=5;
        System.out.println("Enter principal amout:-");
        double p = sc.nextDouble();
        System.out.println("Enter rate:- ");
        double r = sc.nextDouble();
        System.out.println("Enter time:- ");
        double t = sc.nextDouble();
        double si = (p * r * t)/100;
        System.out.println("Simple Intrest is " + si);
    }
}
