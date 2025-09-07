public class FindMissingElementInArryXOR {
    public static void main(String[] args) {
        int[] a = {1,2,3,4,5,6,8,9};
        int xor1 = a[0];
        int xor2 = 1;
        for (int i = 1; i< a.length; i++){
            xor1 = xor1 ^ a[i];
        }
        for (int i =2; i<=(a.length+1); i++){
            xor2 = xor2 ^ i;
        }

        System.out.println("Missing Element is:- "+ (xor1 ^ xor2));

    }
}
