import java.util.Comparator;
import java.util.TreeSet;
class UserComparator implements Comparator{
    @Override
    public int compare(Object o1, Object o2) {
        Integer data1=(Integer) o1;
        Integer data2=(Integer) o2;
        if(data2>data1) return +1;
        else if (data2<data1) return -1;
        else return 0;
    }
}


public class L7_Collection_Treeset1{
    public static void main(String[] args) {
        TreeSet<Integer> ts=new TreeSet<>(new UserComparator());
        ts.add(10);
        ts.add(50);
        ts.add(30);
        ts.add(1);

        System.out.println(ts);         //Sorted order Implmentation
    }
}
