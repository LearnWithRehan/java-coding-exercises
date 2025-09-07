public class FindMissingElemInArray {
    public static void main(String[] args) {
        int[] a = {1,2,3,4,5,6,8,9};
        int tot_exp_ele = a.length+1;
        int totalsum = tot_exp_ele *(tot_exp_ele+1)/2;
        int sum = 0;
        for (int i =0; i<a.length; i++){
            sum = sum + a[i];
        }
        System.out.println("Missing no is:-"+ (totalsum-sum));
    }
}
