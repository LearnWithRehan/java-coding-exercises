public class TwoDimArray {
    public static void main(String[] args) {
        int[][] a = {{10,30,50},{30,60,30,50}};
        for (int i = 0; i<a.length; i++){
            for (int j = 0; j<a[i].length; j++){
                System.out.print(a[i][j]+ " ");
            }
            System.out.println();
        }
    }
}
