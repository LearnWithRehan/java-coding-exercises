import java.util.Scanner;

public class HexagonArea {
    public static void main(String[] args) {
       // Area = (3 * √3 / 2) * s² this is formula

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the side lenght of the hexagon");
        double side = sc.nextDouble();
        double area = (3 * Math.sqrt(3) /2) * (side * side);
        System.out.println("Area of the hexagon: "+ area);
        sc.close();
    }
}
