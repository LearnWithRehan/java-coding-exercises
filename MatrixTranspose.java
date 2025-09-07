import java.util.Scanner;

public class MatrixTranspose {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of rows:- ");
        int rows = sc.nextInt();
        System.out.println("Enter number of column:- ");
        int column = sc.nextInt();
        int[][] matrix = new int[rows][column];
        int[][] transpose = new int[column][rows];
        System.out.println("Enter Matrix Element");
        for (int i =0; i<rows; i++){
            for (int j =0; j<column; j++){
                matrix[i][j] = sc.nextInt();
            }
        }

        //calculate transpose

        for (int i =0; i<rows; i++){
            for (int j =0; j<column; j++){
                transpose[j][i] = matrix[i][j];
            }
        }

        System.out.println("Transpose Element:- ");
        for (int i =0; i<column; i++){
            for (int j=0; j<rows; j++){
                System.out.print(transpose[i][j]+ " ");
            }
            System.out.println();
        }
        sc.close();
    }
}
