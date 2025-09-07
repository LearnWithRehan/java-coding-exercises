import java.util.Scanner;

public class calculatorusingdowhileloop {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Select yes/no");
        String ys = scanner.next();
        do {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter first number:- ");
            int num1 = sc.nextInt();
            System.out.println("Enter second number:- ");
            int num2 = sc.nextInt();
            System.out.println("Select symbol(+,-,*,/)");
            String sym = sc.next();
            int result;
            switch (sym){
                case "+":
                    result = num1 + num2;
                    System.out.println("Sum is: " + result);
                    break;
                case "-":
                    result = num1 - num2;
                    System.out.println("Sub is: " + result);
                    break;
                case "*":
                    result = num1 * num2;
                    System.out.println("Multiplication is: " + result);
                    break;
                case "/":
                    result = num1 / num2;
                    System.out.println("Division is: " + result);
                    break;
                default:
                    System.out.println("Invalid symbol");
                    System.out.println("Please select valid symbol");
            }
            System.out.println("Do you to continue (Press y for yes and n for no");
            ys = scanner.next();
        }while (ys.equals("y") || (ys.equals("Y")));


    }
}
