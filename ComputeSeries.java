import java.util.Scanner;

public class ComputeSeries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Input number: ");
        int n = sc.nextInt();

        //create terms: nn and nnn
        String s1 = Integer.toString(n);
        String s2 = s1 + s1; //nn
        String s3 = s1 + s1 + s1; //nnn

        int term1 = Integer.parseInt(s1);
        int term2 = Integer.parseInt(s2);
        int term3 = Integer.parseInt(s3);
        int sum = term1 + term2 + term3;

        System.out.println(term1 + " + " + term2 + " + "+ term3);
        System.out.println("Sum:= " + sum);
        sc.close();
    }
}
