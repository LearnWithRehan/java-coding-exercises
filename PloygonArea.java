import java.util.Scanner;

public class PloygonArea {
    public static void main(String[] args) {
        // Formula for regular polygon:
        // Area = (n * s²) / (4 * tan(π / n))
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of sides(n): ");
        int n = sc.nextInt();
        System.out.println("Enter the length of each side(s): ");
        double s = sc.nextDouble();
        double area = (n * s * s) / (4 * Math.tan(Math.PI/n));
        System.out.println("Area of the polygon: "+ area);
    }
}
