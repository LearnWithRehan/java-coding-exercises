import java.util.ArrayList;

public class CollectionDemo {
    public static void main(String[] args) {
        ArrayList arrayList = new ArrayList<>();
        arrayList.add(100);
        arrayList.add(200);
        arrayList.add("Rehan");
        System.out.println(arrayList);

        ArrayList arrayList1 = new ArrayList<>();
        arrayList1.add("Rehan");
        arrayList1.add("Khan");
        System.out.println(arrayList1);

        arrayList.addAll(arrayList1);
        System.out.println(arrayList);
    }
}
