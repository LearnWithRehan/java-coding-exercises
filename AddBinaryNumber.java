public class AddBinaryNumber {
    public static void main(String[] args) {
        String binary1 = "1010";
        String binary2 = "1101";

        int num1 = Integer.parseInt(binary1,2);
        int num2 = Integer.parseInt(binary2,2);

        int sum = num1 + num2;

        String binarysum = Integer.toBinaryString(sum);

        System.out.println("First Binary: "+ binary1);
        System.out.println("Second Binary: "+ binary2);
        System.out.println("Sum in Binary: "+ binarysum);
    }
}
