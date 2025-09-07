public class MultipleDimArray {
    public static void main(String[] args) {
        int[][][] a = {{{10,30,40},{30,53,40},{70,60}}};
        for (int i = 0; i<a.length; i++){
            for (int j = 0; j<a[i].length; j++){
                for (int k =0; k<a[i][j].length; k++){
                    System.out.print(a[i][j][k]+ " ");
                }
                System.out.println();
            }
        }
    }
}
