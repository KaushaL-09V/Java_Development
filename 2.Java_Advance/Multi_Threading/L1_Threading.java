package Multi_Threading;

class ThreadTest extends Thread{
    @Override
    public void run() {
        for(int i=0;i<5;i++){
            System.out.println(Thread.currentThread());
            System.out.println("Child hread executed");
        }
    }
}


public class L1_Threading {
    public static void main(String[] args) {
        ThreadTest t1=new ThreadTest();
        t1.start();
        for(int i=0;i<5;i++){
            System.out.println("Main thread executed");
        }
    }
}
