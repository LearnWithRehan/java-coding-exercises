import java.util.Scanner;

public class PrimenumberList {
    public static void main(String[] args) {

        System.out.println("Prime numbers between 1 and 100 are:");
//solution1
//        for (int i = 2; i <= 100; i++) {
//            if (isPrime(i)) {
//                System.out.print(i + " ");
//            }
//        }
//    }
//
//    // Method to check if a number is prime
//    public static boolean isPrime(int number) {
//        if (number <= 1) return false;
//
//        for (int i = 2; i <= Math.sqrt(number); i++) {
//            if (number % i == 0) return false;
//        }
//
//        return true;


        //solution2

        for (int i = 2; i<=100; i++){
            boolean isprime = true;
            for (int j = 2; j<i; j++){
                if (i % j == 0){
                    isprime = false;
                    break;
                }
            }
            if (isprime){
                System.out.print(i + " ");
            }
        }

    }
}
