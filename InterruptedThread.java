public class InterruptedThread extends Thread{
    public void run(){
        try {
           for (int i =1; i<=5; i++){
               System.out.println(i);
               Thread.sleep(5000);
           }
        }catch (Exception e){
            System.out.println("Interrupted Thread:- "+ e);
        }
    }
    public static void main(String[] args) {
        InterruptedThread interruptedThread = new InterruptedThread();
        interruptedThread.start();
        interruptedThread.interrupt();
    }
}
