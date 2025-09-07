public class RemoveDuplicacy3 {
    public static void main(String[] args) {
        int[] a = {1,2,5,7,1,3,70,20,7};
        int[] tempArray = new int[a.length];
        int temp;
        for (int i =0; i<a.length; i++){
            for (int j =i+1; j<a.length; j++){
                if (a[i]>= a[j]){
                    temp = a[i];
                    a[i] = a[j];
                    a[j] = temp;
                }


            }

        }

        for (int i =0; i<a.length;i++){
            tempArray[i] = a[i];

        }

        System.out.println("Sorted Array");
        for (int k =0; k<a.length; k++){
            System.out.print(a[k]+ " ");

        }



       //Remove Duplicate Element

        // Remove Duplicates from tempArray
        int[] noDuplicate = new int[tempArray.length];
        int index = 0;
        noDuplicate[index++] = tempArray[0];

        for (int i = 1; i < tempArray.length; i++) {
            if (tempArray[i] != tempArray[i - 1]) {
                noDuplicate[index++] = tempArray[i];
            }
        }

        System.out.println("\nArray after removing duplicates:");
        for (int i = 0; i < index; i++) {
            System.out.print(noDuplicate[i] + " ");
        }

    }
}
