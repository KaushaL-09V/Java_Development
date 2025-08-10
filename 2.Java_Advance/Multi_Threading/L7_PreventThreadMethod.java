package Multi_Threading;
class YieldDemo implements Runnable{
    @Override
    public void run() {
        for (int i = 0; i < 6; i++) {
            System.out.println(Thread.currentThread().getName()+":"+i);
            Thread.yield();
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
class YieldDemo1 implements Runnable{
    @Override
    public void run() {
        for (int i = 0; i < 6; i++) {
            System.out.println(Thread.currentThread().getName()+":"+i);
            Thread.yield();
        }
    }
}

public class L7_PreventThreadMethod {
    public static void main(String[] args) {

        Thread t1=new Thread(new YieldDemo(),"Thread1");
        Thread t2=new Thread(new YieldDemo1(),"Thread2");
        t1.start();
        t2.start();
//        for (int i = 0; i < 6; i++) {
////            System.out.println(Thread.currentThread().getName());
//            System.out.println("Main Thread");
//        }
    }
}
