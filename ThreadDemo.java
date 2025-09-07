public class ThreadDemo {
    public static void main(String[] args) {
        System.out.println("Hello");
        System.out.println(Thread.currentThread().getName());
        Thread.currentThread().setName("Rehan");
       System.out.println(Thread.currentThread().getName());
        System.out.println(10/0);
    }
}
