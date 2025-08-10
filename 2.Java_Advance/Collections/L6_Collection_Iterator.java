import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class L6_Collection_Iterator {
    public static void main(String[] args) {
        ArrayList<Integer> al=new ArrayList<>();
        al.add(10);
        al.add(20);
        al.add(130);
        al.add(48);
        al.add(50);


        System.out.println(al);
/*----------------Iterator----------------
        Iterator<Integer> iterator=al.iterator();
        while(iterator.hasNext()){
            Integer data=iterator.next();
            if (data==20){
                iterator.remove();
            }
            System.out.println(data);
        }


        System.out.println(al);
*/
/*
//---------------------List Iterator-------------
        ListIterator<Integer> li=al.listIterator();
        while(li.hasNext()){              //Forward Direction
            Integer data=li.next();
            System.out.println(data);
        }
*/
        int count=0;
        ListIterator<Integer> li=al.listIterator();
        while(li.hasNext()){
            Integer data=li.next();
//            System.out.println(data);
            count++;
            if(count==5) {
                System.out.println("4 aa gaya hai");
                while(li.hasPrevious()){
                    Integer data2 =li.previous();
                    System.out.println(data2);
                }
                System.out.println("Ab Khatam ho gaya");
            }
        }
    }
}
