class A{
    String message = "Message from class A";
}
public class SuperkeywordDemo extends A {
    void printMessage(){
        System.out.println(super.message);
    }
    public static void main(String[] args) {
        SuperkeywordDemo superkeywordDemo = new SuperkeywordDemo();
        superkeywordDemo.printMessage();
    }
}
