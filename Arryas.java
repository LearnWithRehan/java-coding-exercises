public class Arryas {
    public static void main(String[] args) {
        int[][] a = {{10,20,30,40},{30,50,80}};
        for (int i = 0;i<a.length; i++){
           for (int j=0; j<a[i].length; j++){
               System.out.print(a[i][j]+ " ");
           }
            System.out.println();
        }
    }
}
