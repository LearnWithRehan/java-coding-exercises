import java.io.File;
import java.util.Scanner;

public class FileSizeFinder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the file path: ");
        String filepath = sc.nextLine();
        File file = new File(filepath);

        if (file.exists() && file.isFile()){
            long sizeInBytes = file.length();
            double sizeInKB = (double) sizeInBytes / 1024;
            double sizeInMB = sizeInKB / 1024;

            System.out.println("File: "+ file.getName());
            System.out.println("Size in Bytes: "+ sizeInBytes);
            System.out.println("Size in KB: "+ String.format("%.2f",sizeInKB));
            System.out.println("Size in MB: "+ String.format("%.2f", sizeInMB));
        }else {
            System.out.println("File does not exist or is not a valid file.");
        }
        sc.close();
    }
}
