public class MultiDArray {
    public static void main(String[] args) {
        int[][] a = {{10,20,50,20,30,40},{20,40,60},{60,20,50,20}};
        for (int i = 0; i<a.length; i++){
            for (int j = 0; j<a[i].length; j++){
                System.out.print(a[i][j]+ " ");
            }
        }
    }
}
