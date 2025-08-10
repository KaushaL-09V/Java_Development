import java.util.*;
class Test
{
    static Vector<Integer> list = new Vector<>();
//    static ArrayList<Integer> list = new ArrayList<>();
}
class First extends Thread
{
    public void run(){
        for (int i=1 ; i<=100000 ; i++)
        {
            Test.list.add(i);
//            System.out.println(i);
        }
    }
}
class Second extends Thread
{
    public void run(){
        for (int i=1 ; i<=100000 ; i++)
        {
            Test.list.add(i);
//            System.out.println(i);
        }
    }
}


public class P1_ArraylistNotSync {
    public static void main(String[] args) throws Exception {
        First f = new First();
        Second s = new Second();
        f.start();
        s.start();
        f.join();
        s.join();
        System.out.println("List size is : " + Test.list.size());

    }
}
