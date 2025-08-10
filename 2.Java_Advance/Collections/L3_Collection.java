import java.util.LinkedList;
import java.util.Queue;

public class L3_Collection {
    public static void main(String[] args) {
        Queue<Integer> queue=new LinkedList<>();  //Queue implement linked list
        queue.add(10);
        queue.add(20);
        queue.add(30);
        queue.add(10);      //Allowed Duplicates
        System.out.println(queue);



//------------>To Give First Element<------------
        System.out.println(queue.peek());

//------------>TO implement element in top<-------------
        System.out.println(queue.offer(45));
//------------>To Deleting element in rear<------------
        System.out.println(queue.poll());
    }
}
