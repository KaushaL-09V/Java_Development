package Multi_Threading;
//If my Entire method is sensitive so i used Synchronized method
//If my somepart of the method was sesitive so i can used Synchronized Keyword:synchronized(This){......}
//class SavingAcc{
//    public synchronized void withdraw(String name)  {
//        System.out.println("Hello: ");
//        for (int i = 0; i < 5; i++) {
//            try {
//                Thread.sleep(1000);
//            }catch (Exception e){
//                System.out.println(e.getMessage());
//            }
//            System.out.println(name);
//        }
//    }
//}
//class MyThread extends Thread{
//    SavingAcc s;
//    String name;
//    MyThread(SavingAcc s,String name){
//        this.s=s;
//        this.name=name;
//    }
//
//    @Override
//    public void run() {
//        s.withdraw(name);
//    }
//}
//Idea for multiThreading  (java 1.0 and java1.5 & java1.8 and java 1.7)
//If Three API mand two main API and Only one API is main-->INterthread Communication


//Interthread Communication(3):Wait(),notify(),notifyall()
class SavingAccount{

    public synchronized void withdraw(String name)  {
        for (int i=0;i<5;i++)
        {
            System.out.print("Hello: ");
            try{
                Thread.sleep(1000);
            }
            catch (Exception e)
            {
                System.out.println(e.getMessage());
            }
            System.out.println(name);
        }
        System.out.print("********************Transaction Completed*****************");
    }
}

class MyThreadAccount extends Thread
{
    SavingAccount s;
    String name;
    MyThreadAccount(SavingAccount s,String name)
    {
        this.s=s;
        this.name=name;
    }

    @Override
    public void run() {
        s.withdraw(name);
    }
}

public class L9_SynchronizationEx2 {
    public static void main(String[] args) {
//        SavingAcc savingAcc=new SavingAcc();
//        MyThread t1=new MyThread(savingAcc,"Pati");
//        MyThread t2=new MyThread(savingAcc,"Biwi");
//        t1.start();
//        t2.start();

        SavingAccount savingAccount=new SavingAccount();
        MyThreadAccount t1=new MyThreadAccount(savingAccount,"Mikkey");
        MyThreadAccount t2=new MyThreadAccount(savingAccount,"Mouse");
        t1.start();
        t2.start();
    }
}
