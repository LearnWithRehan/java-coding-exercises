public class R_Pattern {
    public static void main(String[] args) {
        int n = 7; // Height of the pattern

        for (int i = 0; i < n; i++) {
            // First column always '*'
            System.out.print("*");

            // Top half (including middle)
            if (i == 0 || i == n / 2) {
                for (int j = 1; j < n - 1; j++) {
                    System.out.print(" *");
                }
            } else if (i < n / 2) {
                for (int j = 1; j < n - 1; j++) {
                    if (j == n - 2)
                        System.out.print(" *");
                    else
                        System.out.print("  ");
                }
            } else {
                // Bottom diagonal part
                for (int j = 1; j <= i; j++) {
                    if (j == i)
                        System.out.print(" *");
                    else
                        System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}
