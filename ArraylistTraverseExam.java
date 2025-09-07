import java.util.ArrayList;

public class ArraylistTraverseExam {
    public static void main(String[] args) {
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add("Rehan");
        arrayList.add("Khan");
        arrayList.add("Farhan");
        arrayList.add("Siran");
        arrayList.add("Kamran");
        arrayList.add("Roj");
       // System.out.println(arrayList);

        for (int i = 0; i<arrayList.size(); i++){
            System.out.print(arrayList.get(i)+" ");
        }
    }
}
