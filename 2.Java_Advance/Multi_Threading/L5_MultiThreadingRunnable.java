package Multi_Threading;

class mythread implements Runnable{
    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println("Thread is Running by Runnable interface");
        }
    }
}
public class L5_MultiThreadingRunnable {
    public static void main(String[] args) {
        mythread t1=new mythread();
        Thread t11=new Thread(t1);

//        Thread t1=new Thread(new mythread());
        t11.start();
        for (int i = 0; i < 5; i++) {
            System.out.println("Main Thread Executed");
        }
    }
}
