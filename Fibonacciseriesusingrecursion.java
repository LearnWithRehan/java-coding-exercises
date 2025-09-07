import java.util.Scanner;

public class Fibonacciseriesusingrecursion {
    static  int a = 0,b=1,c;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter how many number print for fibonacci series :=");
        int num = sc.nextInt();
        System.out.print(a+" "+b);
        Fibonacciseriesusingrecursion fb = new Fibonacciseriesusingrecursion();
        fb.fibonac(num);
    }
    void fibonac(int i){
        if (i >=1){
            c = a + b;
            System.out.print(c+ " ");
            a = b;
            b = c;
            fibonac(i-1);
        }

    }
}
