//Executing each task simultaniously
//Process Based MultiTasking:Executing several task simultaniously where each task is saperate
//THreadbased multistasking:Executing several task

//Ways to define thread: 1) By extending thread class 2)By implementing Runnable interface

import javax.swing.plaf.TableHeaderUI;

class ThreadTest extends Thread{
    @Override
    public void run() {            //Task will be in this method
        for(int i=0;i<5;i++){
//            System.out.println(Thread.currentThread());
            System.out.println("Child Thread is executing");
        }
    }
}


public class L_5Threading {
    public static void main(String[] args) {
        ThreadTest t1=new ThreadTest();
        t1.start();
        for(int i=0;i<5;i++){
//            System.out.println(Thread.currentThread());
            System.out.println("Main Thread executing.....");
        }
    }
}
