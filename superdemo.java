class DemoCalss{
    String message = "Message from class democlass";
}
public class superdemo extends DemoCalss{
    void printmessage(){
        System.out.println(super.message);
    }
    public static void main(String[] args) {
     superdemo superdemo = new superdemo();
     superdemo.printmessage();
    }
}
