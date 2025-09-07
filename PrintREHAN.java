public class PrintREHAN {
    public static void main(String[] args) {
        int n = 7; // Height of letters

        for (int i = 0; i < n; i++) {
            // R
            for (int j = 0; j < n; j++) {
                if (j == 0 || (i == 0 && j < n - 1) || (i == n / 2 && j < n - 1) || (j == n - 1 && i > 0 && i < n / 2) || (i - j == n / 2))
                    System.out.print("*");
                else
                    System.out.print(" ");
            }
            System.out.print("  "); // Space between letters

            // E
            for (int j = 0; j < n; j++) {
                if (j == 0 || i == 0 || i == n - 1 || i == n / 2)
                    System.out.print("*");
                else
                    System.out.print(" ");
            }
            System.out.print("  ");

            // H
            for (int j = 0; j < n; j++) {
                if (j == 0 || j == n - 1 || i == n / 2)
                    System.out.print("*");
                else
                    System.out.print(" ");
            }
            System.out.print("  ");

            // A
            for (int j = 0; j < n; j++) {
                if ((j == 0 || j == n - 1) && i != 0 ||
                        i == 0 && j > 0 && j < n - 1 ||
                        i == n / 2)
                    System.out.print("*");
                else
                    System.out.print(" ");
            }
            System.out.print("  ");

            // N
            for (int j = 0; j < n; j++) {
                if (j == 0 || j == n - 1 || i == j)
                    System.out.print("*");
                else
                    System.out.print(" ");
            }

            System.out.println(); // Move to next row
        }
    }
}
