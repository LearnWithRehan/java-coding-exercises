import java.util.Scanner;

public class LinSearchingString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Searching name:- ");
        String[] a = {"Rehan","Khan","Ezaz","Farhan","Siran"};
        String item = sc.next();
        int temp =0;
        for (int i =0; i<a.length; i++){
            if (a[i].equals(item)){
                System.out.println("Name are present "+i+ " is this position");
                temp += 1;
            }
        }
        if (temp == 0){
            System.out.println("Not present here");
        }
    }
}
