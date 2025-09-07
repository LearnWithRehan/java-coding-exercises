import java.util.Scanner;

public class ConvertSecondToHMS {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Input second: ");
        int second = sc.nextInt();

        int S = second % 60;
        int H = second / 60;
        int M = H % 60;
        H = H / 60;

        System.out.println(H + " : "+ M + " : "+ S);
    }
}
