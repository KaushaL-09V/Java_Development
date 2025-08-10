package Multi_Threading;
class JoinDemo implements Runnable{
    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println(Thread.currentThread().getName()+":"+i);
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

        }
    }
}

public class L8_JoinMethod {
    public static void main(String[] args) throws InterruptedException {
        Thread t1=new Thread(new JoinDemo(),"Join-Test_1");
        t1.start();
        t1.join(1000);
        for (int i = 0; i < 5; i++) {
            System.out.println(Thread.currentThread().getName()+":"+i);
        }
    }
}
