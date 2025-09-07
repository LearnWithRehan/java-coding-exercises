public class staticMemebertest {

    static void my_method(){
        System.out.println("Test method");
    }

    static String name = "rehan";

    public static void main(String[] args) {
        staticMemebertest staticMemebertest = new staticMemebertest();
        staticMemebertest.my_method();
        System.out.println(name);
    }
}
