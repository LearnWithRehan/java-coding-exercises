public class MultipleBinaryNumber {
    public static void main(String[] args) {
        String binary1 = "10";
        String binary2 = "11";

        int num1 = Integer.parseInt(binary1,2);
        int num2 = Integer.parseInt(binary2,2);
        int product = num1 * num2;

        String productbinary = Integer.toBinaryString(product);

        System.out.println("First Binary: "+ binary1);
        System.out.println("Second Binary: "+ binary2);
        System.out.println("Multiply Binary: "+ productbinary);
    }
}
