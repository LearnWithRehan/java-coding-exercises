import java.io.File;
import java.io.IOException;

public class FileText {
    public static void main(String[] args) {
        try {
            File f = new File("D:\\test.txt");
            if (f.createNewFile()){
                System.out.println("File create success " + f.getName());
            }else {
                System.out.println("File Already created");
            }
        }catch (IOException e){
            System.out.println("an error occourred while file creating time");
            e.printStackTrace();
        }
    }
}
