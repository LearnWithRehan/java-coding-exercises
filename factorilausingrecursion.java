import java.util.Scanner;

public class factorilausingrecursion {
    static int factorial = 1;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter factorial number:- ");
        int num = sc.nextInt();
        factorilausingrecursion fc = new factorilausingrecursion();
        fc.fact(num);
        System.out.println(factorial);

    }

    void fact(int num) {
        if (num >= 1) {
            factorial = factorial * num;
            fact(num - 1);
        }


    }

}
